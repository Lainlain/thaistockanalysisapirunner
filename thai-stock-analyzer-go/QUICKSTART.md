# Thai Stock Analyzer - Quick Start Guide

## Prerequisites

- Go 1.21 or higher installed
- Internet connection
- Basic knowledge of command line

## Installation Steps

### 1. Clone and Setup

```bash
# Navigate to project directory
cd thai-stock-analyzer-go

# Download dependencies
go mod download
```

### 2. Configuration

```bash
# Copy example environment file (optional)
cp .env.example .env

# Edit config/config.yaml to customize settings
# Key settings to review:
# - schedule.timezone (default: Asia/Bangkok)
# - logging.level (debug, info, warn, error)
# - server URLs
```

### 3. Build

```bash
# Option 1: Using Make
make build

# Option 2: Using go build directly
go build -o bin/analyzer cmd/analyzer/main.go
```

### 4. Run

```bash
# Option 1: Using Make
make run

# Option 2: Run binary directly
./bin/analyzer

# Option 3: With custom config
./bin/analyzer -config /path/to/custom/config.yaml
```

## Verify Installation

After running, you should see:

```
{"level":"info","time":"2025-11-07T09:30:00+07:00","message":"Starting Thai Stock Analyzer"}
{"level":"info","message":"Scheduled job","job":"Morning Open","time":"09:32:00"}
{"level":"info","message":"Application started successfully. Waiting for scheduled jobs..."}
```

## Testing

```bash
# Run all tests
make test

# Run with coverage
make test-coverage
```

## Common Commands

```bash
make help          # Show all available commands
make build         # Build the application
make run           # Build and run
make test          # Run tests
make clean         # Clean build artifacts
make fmt           # Format code
make lint          # Run linter
```

## Docker Deployment

```bash
# Build and run with Docker Compose
docker-compose up -d

# View logs
docker-compose logs -f

# Stop
docker-compose down
```

## Schedule Overview

The application will automatically run at these times (Asia/Yangon timezone):

- **09:50** - Morning Open
- **12:10** - Morning Close
- **14:00** - Afternoon Open
- **16:20** - Afternoon Close

## Troubleshooting

### "Cannot find package"
```bash
go mod download
go mod tidy
```

### "Permission denied" when running binary
```bash
chmod +x bin/analyzer
```

### Timezone issues
```bash
# Linux
export TZ=Asia/Yangon

# Or set in config.yaml:
schedule:
  timezone: "Asia/Yangon"
```

### Test the scraper manually
```bash
# Run with debug logging
LOGGING_LEVEL=debug ./bin/analyzer
```

## Next Steps

1. Review the logs to ensure scheduled jobs are registered
2. Wait for the next scheduled time or modify schedule for testing
3. Monitor the application output
4. Check the API endpoint to verify data is being posted

## Support

- See [README.md](README.md) for detailed documentation
- Check [troubleshooting section](README.md#troubleshooting)
- Report issues on GitHub
