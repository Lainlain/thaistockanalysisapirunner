# Thai Stock Analyzer (Go Edition)

🚀 A professional Go implementation of Thai stock market data scraper and lottery prediction analyzer.

[![Go Versio### 📊 Market Schedule

The analyzer runs automatically at these times (Asia/Yangon timezone):

| Session           | Time    | Description                    |
|-------------------|---------|--------------------------------|
| Morning Open      | 09:50   | Market opens - fetch opening data |
| Morning Close     | 12:10   | Market closes - fetch closing data |
| Afternoon Open    | 14:00   | Market reopens - fetch opening data |
| Afternoon Close   | 16:20   | Market closes - fetch closing data |/img.shields.io/badge/Go-1.21+-00ADD8?style=flat&logo=go)](https://go.dev/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

## 📋 Overview

This application automatically scrapes Thai stock market data from `thaistockanalysis.com` and lottery results from `lottosociety.com`, applies sophisticated prediction algorithms, and posts analyzed data to an API endpoint at scheduled market times.

**Migrated from**: B4J (Basic4Java) project to idiomatic Go with modern best practices.

## ✨ Features

- ⏰ **Automated Scheduling** - Runs at specific Thai stock market session times
- 🕷️ **Web Scraping** - Extracts data from lottery and stock websites using goquery
- 🧮 **Prediction Algorithms** - Implements lottery number generation based on digit frequency analysis
- 📊 **Market Data Analysis** - Tracks SET index and changes across 4 daily sessions
- 🌐 **API Integration** - Posts processed data to external APIs
- 📝 **Structured Logging** - JSON and console logging with zerolog
- ⚙️ **Configuration** - YAML-based config with environment override support
- 🛡️ **Graceful Shutdown** - Proper cleanup on SIGTERM/SIGINT
- ✅ **Unit Tested** - Comprehensive test coverage for core algorithms

## 🏗️ Architecture

```
thai-stock-analyzer-go/
├── cmd/
│   └── analyzer/           # Application entry point
│       └── main.go
├── internal/               # Private application code
│   ├── analyzer/          # Core analysis orchestration
│   ├── calculator/        # Mathematical algorithms
│   ├── client/            # HTTP API client
│   ├── config/            # Configuration management
│   ├── logger/            # Logging setup
│   ├── models/            # Data structures
│   ├── scheduler/         # Cron job scheduling
│   └── scraper/           # Web scraping logic
├── config/
│   └── config.yaml        # Application configuration
├── go.mod                 # Go module definition
├── go.sum                 # Dependency checksums
├── Makefile               # Build automation
└── README.md
```

### Data Flow

```
┌─────────────────────────────────────────────────────────────────┐
│                      SCHEDULER (Cron)                           │
│  Morning: 09:32, 12:03 | Afternoon: 13:33, 16:13 (ICT)         │
└────────────────┬────────────────────────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────────────────────────┐
│                        ANALYZER                                 │
│  ┌─────────────────────────────────────────────────┐           │
│  │ 1. Fetch lottery topics from lottosociety.com   │           │
│  │ 2. Parse dates & extract topic IDs              │           │
│  │ 3. Download topic data (SET index, changes)     │           │
│  │ 4. Fetch Myanmar lottery results                │           │
│  │ 5. Apply prediction algorithms                  │           │
│  │ 6. Generate formatted predictions               │           │
│  │ 7. POST to thaistockanalysis.com API           │           │
│  └─────────────────────────────────────────────────┘           │
└────────────────┬────────────────────────────────────────────────┘
                 │
    ┌────────────┼────────────┐
    ▼            ▼            ▼
┌─────────┐  ┌──────────┐  ┌────────┐
│ SCRAPER │  │CALCULATOR│  │ CLIENT │
│ (goquery│  │ (algorithms)│  │ (HTTP) │
└─────────┘  └──────────┘  └────────┘
```

## 🔧 Installation

### Prerequisites

- Go 1.21 or higher
- Internet connection for scraping

### Clone and Build

```bash
# Clone the repository
git clone https://github.com/yourusername/thai-stock-analyzer-go.git
cd thai-stock-analyzer-go

# Download dependencies
go mod download

# Build the application
go build -o bin/analyzer cmd/analyzer/main.go

# Or use Make
make build
```

## 🚀 Usage

### Quick Start

```bash
# Run with default config
./bin/analyzer

# Run with custom config
./bin/analyzer -config /path/to/config.yaml
```

### Configuration

Edit `config/config.yaml`:

```yaml
app:
  name: "Thai Stock Analyzer"
  environment: "production"

server:
  stock_api_url: "https://thaistockanalysis.com/api/market-data-analysis"
  lottery_url: "https://www.lottosociety.com/index.php?board=4.0"

schedule:
  morning_open: "09:50:00"
  morning_close: "12:10:00"
  afternoon_open: "14:00:00"
  afternoon_close: "16:20:00"
  timezone: "Asia/Yangon"

logging:
  level: "info"       # debug, info, warn, error
  format: "console"   # json, console
  output: "stdout"    # stdout, file
```

### Environment Variables

Override config values using environment variables:

```bash
export APP_ENVIRONMENT=production
export LOGGING_LEVEL=debug
export SCHEDULE_TIMEZONE=Asia/Bangkok
./bin/analyzer
```

## 📊 Market Schedule

The analyzer runs automatically at these times (Asia/Bangkok timezone):

| Session           | Time    | Description                    |
|-------------------|---------|--------------------------------|
| Morning Open      | 09:32   | Market opens - fetch opening data |
| Morning Close     | 12:03   | Market closes - fetch closing data |
| Afternoon Open    | 13:33   | Market reopens - fetch opening data |
| Afternoon Close   | 16:13   | Market closes - fetch closing data |

## 🧮 Prediction Algorithms

### Core Functions

1. **DigitSumMod10**: Sums all digits in a number and returns mod 10
   ```go
   DigitSumMod10(123) // Returns 6 (1+2+3=6)
   ```

2. **GenerateThreeGradeIDs**: Creates 3 lottery IDs from a single digit
   ```go
   GenerateThreeGradeIDs(5) // Returns ["5814", "639", "741"]
   ```

3. **MostFrequentDigit**: Finds the most common digit (0-9)
   ```go
   MostFrequentDigit("111223") // Returns 1
   ```

4. **GeneratePredictions**: Combines IDs with frequent digits
   ```go
   // Generates combinations like "++12", "++13", "++14"
   ```

## 🧪 Testing

```bash
# Run all tests
go test ./...

# Run tests with coverage
go test -cover ./...

# Run tests for specific package
go test ./internal/calculator -v

# Generate coverage report
go test -coverprofile=coverage.out ./...
go tool cover -html=coverage.out
```

## 🔨 Development

### Project Structure (Clean Architecture)

- **cmd/**: Application entry points
- **internal/**: Private application code (not importable by other projects)
  - **analyzer/**: Business logic orchestration
  - **calculator/**: Domain logic (pure functions)
  - **scraper/**: Infrastructure (web scraping)
  - **client/**: Infrastructure (HTTP client)
  - **models/**: Domain models
  - **config/**: Configuration management
  - **scheduler/**: Job scheduling

### Makefile Commands

```bash
make build      # Build binary
make test       # Run tests
make lint       # Run linter
make clean      # Clean build artifacts
make run        # Build and run
make deps       # Download dependencies
```

### Adding a New Feature

1. Define models in `internal/models/`
2. Implement business logic in appropriate package
3. Add tests
4. Update configuration if needed
5. Update documentation

## 📝 API Format

### Request to Thai Stock API

```json
{
  "date": "2025-11-07",
  "morning_open": {
    "index": "1234.56",
    "change": "+12.34",
    "highlights": "<b>++123 ++456</b><br>"
  },
  "morning_close": {
    "index": "1235.67",
    "change": "+13.45"
  }
}
```

## 🔍 Logging

Structured logging with zerolog:

```json
{
  "level": "info",
  "time": "2025-11-07T09:32:00+07:00",
  "caller": "analyzer/analyzer.go:45",
  "message": "Starting analysis",
  "is_morning": true,
  "is_open": true
}
```

## 🛠️ Troubleshooting

### Common Issues

**1. Timezone Issues**
```bash
# Verify timezone data is installed
ls /usr/share/zoneinfo/Asia/Bangkok

# Or set TZ environment variable
export TZ=Asia/Bangkok
```

**2. Network Errors**
- Check internet connection
- Verify URLs in config are accessible
- Check firewall settings

**3. Scraping Failures**
- Website structure may have changed
- Check user agent settings
- Verify timeout settings

## 📦 Dependencies

- [goquery](https://github.com/PuerkitoBio/goquery) - HTML parsing
- [cron/v3](https://github.com/robfig/cron) - Job scheduling
- [zerolog](https://github.com/rs/zerolog) - Structured logging
- [viper](https://github.com/spf13/viper) - Configuration management

## 🔐 Security

- No sensitive data stored
- HTTPS for all external requests
- Environment variable support for secrets
- Configurable user agents

## 📜 License

MIT License - see [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Original B4J implementation
- Thai stock market data providers
- Go community for excellent libraries

## 🤝 Contributing

Contributions welcome! Please:

1. Fork the repository
2. Create a feature branch
3. Add tests for new features
4. Ensure all tests pass
5. Submit a pull request

## 📧 Contact

- GitHub Issues: [Report bugs or request features](https://github.com/yourusername/thai-stock-analyzer-go/issues)
- Email: your.email@example.com

---

**Built with ❤️ using Go**
