package main

import (
	"context"
	"flag"
	"os"
	"os/signal"
	"syscall"
	"time"

	"github.com/rs/zerolog/log"
	"github.com/yourusername/thai-stock-analyzer/internal/analyzer"
	"github.com/yourusername/thai-stock-analyzer/internal/client"
	"github.com/yourusername/thai-stock-analyzer/internal/config"
	"github.com/yourusername/thai-stock-analyzer/internal/logger"
	"github.com/yourusername/thai-stock-analyzer/internal/models"
	"github.com/yourusername/thai-stock-analyzer/internal/scheduler"
	"github.com/yourusername/thai-stock-analyzer/internal/scraper"
)

var (
	configPath = flag.String("config", "config/config.yaml", "Path to configuration file")
	version    = "1.0.0"
	buildTime  = "unknown"
)

func main() {
	flag.Parse()

	cfg, err := config.Load(*configPath)
	if err != nil {
		log.Fatal().Err(err).Msg("Failed to load configuration")
	}

	if err := logger.Setup(logger.Config{
		Level:    cfg.Logging.Level,
		Format:   cfg.Logging.Format,
		Output:   cfg.Logging.Output,
		FilePath: cfg.Logging.FilePath,
	}); err != nil {
		log.Fatal().Err(err).Msg("Failed to setup logger")
	}

	log.Info().
		Str("app", cfg.App.Name).
		Str("version", version).
		Msg("Starting Thai Stock Analyzer")

	scraperClient := scraper.New(
		cfg.Scraper.GetTimeout(),
		cfg.Scraper.UserAgents,
		cfg.Scraper.RequestDelayMinSeconds,
		cfg.Scraper.RequestDelayMaxSeconds,
	)
	apiClient := client.New(
		cfg.Server.StockAPIURL,
		cfg.Server.StockCloseAPIURL,
		cfg.Scraper.GetTimeout(),
		cfg.Scraper.UserAgents[0], // Use first User-Agent for API client
	)
	analyzerInstance := analyzer.New(
		scraperClient,
		apiClient,
		cfg.Server.LotteryURL,
		cfg.Server.MyanmarMorningURL,
		cfg.Server.MyanmarEveningURL,
	)

	sched, err := scheduler.New(scheduler.Config{
		MorningOpen:        cfg.Schedule.MorningOpen,
		MorningClose:       cfg.Schedule.MorningClose,
		AfternoonOpen:      cfg.Schedule.AfternoonOpen,
		AfternoonClose:     cfg.Schedule.AfternoonClose,
		Timezone:           cfg.Schedule.Timezone,
		RandomDelaySeconds: cfg.Schedule.RandomDelaySeconds,
	})
	if err != nil {
		log.Fatal().Err(err).Msg("Failed to create scheduler")
	}

	sched.ScheduleMarketSessions(
		createJobFunc(analyzerInstance, models.SessionState{IsMorning: true, IsOpen: true, Session: models.MorningOpen}),
		createJobFunc(analyzerInstance, models.SessionState{IsMorning: true, IsOpen: false, Session: models.MorningClose}),
		createJobFunc(analyzerInstance, models.SessionState{IsMorning: false, IsOpen: true, Session: models.AfternoonOpen}),
		createJobFunc(analyzerInstance, models.SessionState{IsMorning: false, IsOpen: false, Session: models.AfternoonClose}),
	)

	sched.Start()

	entries := sched.NextRun()
	for _, entry := range entries {
		log.Info().Time("next_run", entry.Next).Msg("Scheduled job")
	}

	log.Info().Msg("Application started successfully")

	// Start timer goroutine to show current time every 10 seconds
	stopTimer := make(chan bool)
	go func() {
		// Load timezone from config
		loc, err := time.LoadLocation(cfg.Schedule.Timezone)
		if err != nil {
			loc = time.Local
		}

		ticker := time.NewTicker(10 * time.Second)
		defer ticker.Stop()

		for {
			select {
			case <-ticker.C:
				now := time.Now().In(loc)
				log.Info().
					Str("current_time", now.Format("15:04:05")).
					Str("timezone", cfg.Schedule.Timezone).
					Msg("⏰ Running...")
			case <-stopTimer:
				return
			}
		}
	}()

	sigChan := make(chan os.Signal, 1)
	signal.Notify(sigChan, os.Interrupt, syscall.SIGTERM)
	<-sigChan

	log.Info().Msg("Shutting down...")
	stopTimer <- true
	sched.Stop()
}

func createJobFunc(a *analyzer.Analyzer, session models.SessionState) scheduler.JobFunc {
	return func(ctx context.Context) error {
		return a.Analyze(ctx, session)
	}
}
