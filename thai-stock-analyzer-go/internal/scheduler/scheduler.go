package scheduler

import (
	"context"
	"fmt"
	"time"

	"github.com/robfig/cron/v3"
	"github.com/rs/zerolog/log"
)

// Config holds scheduler configuration
type Config struct {
	MorningOpen         string
	MorningClose        string
	AfternoonOpen       string
	AfternoonClose      string
	Timezone            string
	RandomDelaySeconds  int
}

// Scheduler manages scheduled tasks for market sessions
type Scheduler struct {
	cron     *cron.Cron
	location *time.Location
	config   Config
}

// JobFunc is the function signature for scheduled jobs
type JobFunc func(ctx context.Context) error

// New creates a new Scheduler instance
func New(config Config) (*Scheduler, error) {
	loc, err := time.LoadLocation(config.Timezone)
	if err != nil {
		return nil, fmt.Errorf("failed to load timezone %s: %w", config.Timezone, err)
	}

	c := cron.New(cron.WithLocation(loc), cron.WithSeconds())

	return &Scheduler{
		cron:     c,
		location: loc,
		config:   config,
	}, nil
}

// ScheduleMarketSessions sets up cron jobs for all market sessions
func (s *Scheduler) ScheduleMarketSessions(
	morningOpenJob JobFunc,
	morningCloseJob JobFunc,
	afternoonOpenJob JobFunc,
	afternoonCloseJob JobFunc,
) error {
	// Schedule morning open (09:32:00)
	if err := s.scheduleJob(s.config.MorningOpen, "Morning Open", morningOpenJob); err != nil {
		return err
	}

	// Schedule morning close (12:03:00)
	if err := s.scheduleJob(s.config.MorningClose, "Morning Close", morningCloseJob); err != nil {
		return err
	}

	// Schedule afternoon open (13:33:00)
	if err := s.scheduleJob(s.config.AfternoonOpen, "Afternoon Open", afternoonOpenJob); err != nil {
		return err
	}

	// Schedule afternoon close (16:13:00)
	if err := s.scheduleJob(s.config.AfternoonClose, "Afternoon Close", afternoonCloseJob); err != nil {
		return err
	}

	return nil
}

// scheduleJob adds a job to the cron scheduler
func (s *Scheduler) scheduleJob(timeStr, name string, job JobFunc) error {
	// Parse time (HH:MM:SS)
	t, err := time.Parse("15:04:05", timeStr)
	if err != nil {
		return fmt.Errorf("invalid time format %s: %w", timeStr, err)
	}

	// Create cron expression for specific time every day
	// Format: "sec min hour * * *" (every day at specific time)
	cronExpr := fmt.Sprintf("%d %d %d * * *", t.Second(), t.Minute(), t.Hour())

	_, err = s.cron.AddFunc(cronExpr, func() {
		ctx := context.Background()
		log.Info().Str("job", name).Msg("Executing scheduled job")
		
		if err := job(ctx); err != nil {
			log.Error().Err(err).Str("job", name).Msg("Job execution failed")
		} else {
			log.Info().Str("job", name).Msg("Job completed successfully")
		}
	})

	if err != nil {
		return fmt.Errorf("failed to schedule %s: %w", name, err)
	}

	log.Info().
		Str("job", name).
		Str("time", timeStr).
		Str("cron", cronExpr).
		Msg("Scheduled job")

	return nil
}

// Start begins the scheduler
func (s *Scheduler) Start() {
	log.Info().Msg("Starting scheduler")
	s.cron.Start()
}

// Stop gracefully stops the scheduler
func (s *Scheduler) Stop() {
	log.Info().Msg("Stopping scheduler")
	ctx := s.cron.Stop()
	<-ctx.Done()
	log.Info().Msg("Scheduler stopped")
}

// Now returns the current time in the scheduler's timezone
func (s *Scheduler) Now() time.Time {
	return time.Now().In(s.location)
}

// NextRun returns the next scheduled run time for debugging
func (s *Scheduler) NextRun() []cron.Entry {
	return s.cron.Entries()
}
