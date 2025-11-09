package config

import (
	"fmt"
	"time"

	"github.com/spf13/viper"
)

// Config holds all application configuration
type Config struct {
	App      AppConfig      `mapstructure:"app"`
	Server   ServerConfig   `mapstructure:"server"`
	Schedule ScheduleConfig `mapstructure:"schedule"`
	Scraper  ScraperConfig  `mapstructure:"scraper"`
	Logging  LoggingConfig  `mapstructure:"logging"`
}

// AppConfig holds application metadata
type AppConfig struct {
	Name        string `mapstructure:"name"`
	Version     string `mapstructure:"version"`
	Environment string `mapstructure:"environment"`
}

// ServerConfig holds server URLs
type ServerConfig struct {
	StockAPIURL       string `mapstructure:"stock_api_url"`
	StockCloseAPIURL  string `mapstructure:"stock_close_api_url"`
	LotteryURL        string `mapstructure:"lottery_url"`
	MyanmarMorningURL string `mapstructure:"myanmar_morning_url"`
	MyanmarEveningURL string `mapstructure:"myanmar_evening_url"`
}

// ScheduleConfig holds scheduling configuration
type ScheduleConfig struct {
	MorningOpen         string `mapstructure:"morning_open"`
	MorningClose        string `mapstructure:"morning_close"`
	AfternoonOpen       string `mapstructure:"afternoon_open"`
	AfternoonClose      string `mapstructure:"afternoon_close"`
	Timezone            string `mapstructure:"timezone"`
	RandomDelaySeconds  int    `mapstructure:"random_delay_seconds"`
}

// ScraperConfig holds scraper settings
type ScraperConfig struct {
	RetryAttempts             int      `mapstructure:"retry_attempts"`
	RetryDelaySeconds         int      `mapstructure:"retry_delay_seconds"`
	TimeoutSeconds            int      `mapstructure:"timeout_seconds"`
	UserAgents                []string `mapstructure:"user_agents"`
	RequestDelayMinSeconds    int      `mapstructure:"request_delay_min_seconds"`
	RequestDelayMaxSeconds    int      `mapstructure:"request_delay_max_seconds"`
}

// LoggingConfig holds logging configuration
type LoggingConfig struct {
	Level    string `mapstructure:"level"`
	Format   string `mapstructure:"format"`
	Output   string `mapstructure:"output"`
	FilePath string `mapstructure:"file_path"`
}

// Load reads configuration from file
func Load(configPath string) (*Config, error) {
	v := viper.New()

	// Set config file path
	v.SetConfigFile(configPath)

	// Set defaults
	setDefaults(v)

	// Read config file
	if err := v.ReadInConfig(); err != nil {
		return nil, fmt.Errorf("failed to read config file: %w", err)
	}

	// Allow environment variable overrides
	v.AutomaticEnv()

	var cfg Config
	if err := v.Unmarshal(&cfg); err != nil {
		return nil, fmt.Errorf("failed to unmarshal config: %w", err)
	}

	return &cfg, nil
}

// setDefaults sets default configuration values
func setDefaults(v *viper.Viper) {
	// App defaults
	v.SetDefault("app.name", "Thai Stock Analyzer")
	v.SetDefault("app.version", "1.0.0")
	v.SetDefault("app.environment", "development")

	// Schedule defaults
	v.SetDefault("schedule.timezone", "Asia/Bangkok")

	// Scraper defaults
	v.SetDefault("scraper.retry_attempts", 3)
	v.SetDefault("scraper.retry_delay_seconds", 2)
	v.SetDefault("scraper.timeout_seconds", 30)
	v.SetDefault("scraper.user_agent", "Mozilla/5.0 (compatible; ThaiStockAnalyzer/1.0)")

	// Logging defaults
	v.SetDefault("logging.level", "info")
	v.SetDefault("logging.format", "json")
	v.SetDefault("logging.output", "stdout")
}

// GetTimeout returns the scraper timeout as time.Duration
func (c *ScraperConfig) GetTimeout() time.Duration {
	return time.Duration(c.TimeoutSeconds) * time.Second
}

// GetRetryDelay returns the retry delay as time.Duration
func (c *ScraperConfig) GetRetryDelay() time.Duration {
	return time.Duration(c.RetryDelaySeconds) * time.Second
}
