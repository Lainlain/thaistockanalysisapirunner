# Two-Endpoint Architecture Update

## Overview
This document describes the critical architectural change to support **two separate API endpoints** for open vs. close market sessions, matching the original B4J application logic.

## Problem Identified
The original B4J application uses TWO different methods to post market data:
- `PoststockData()` - For **OPEN** sessions (morning_open, afternoon_open)
- `postCloseData()` - For **CLOSE** sessions (morning_close, afternoon_close)

The key difference is that **OPEN sessions include a `highlights` field**, while **CLOSE sessions do not**.

## Solution Implemented

### 1. Configuration Changes
**File**: `config/config.yaml`
```yaml
server:
  stock_api_url: "http://localhost:7777/api/market-data-analysis"     # For OPEN sessions
  stock_close_api_url: "http://localhost:7777/api/market-data-close"  # For CLOSE sessions
  lottery_url: "https://www.thailottery.info/"
  myanmar_morning_url: "https://shwemyanmar2d.us/?q=SELECT * FROM dailyresults ORDER BY date DESC"
  myanmar_evening_url: "https://shwemyanmar2d.us/live.php"
```

**File**: `internal/config/config.go`
```go
type ServerConfig struct {
	StockAPIURL       string `mapstructure:"stock_api_url"`        // Open sessions
	StockCloseAPIURL  string `mapstructure:"stock_close_api_url"`  // Close sessions
	LotteryURL        string `mapstructure:"lottery_url"`
	MyanmarMorningURL string `mapstructure:"myanmar_morning_url"`  // Morning lottery
	MyanmarEveningURL string `mapstructure:"myanmar_evening_url"`  // Evening lottery
}
```

### 2. API Client Changes
**File**: `internal/client/client.go`

The `APIClient` now maintains **two base URLs**:
```go
type APIClient struct {
	httpClient *http.Client
	openURL    string  // For open sessions (with highlights)
	closeURL   string  // For close sessions (without highlights)
	userAgent  string
}

func New(openURL, closeURL string, timeout time.Duration, userAgent string) *APIClient {
	return &APIClient{
		httpClient: &http.Client{Timeout: timeout},
		openURL:    openURL,
		closeURL:   closeURL,
		userAgent:  userAgent,
	}
}
```

The `PostMarketData` method now accepts an `isOpen` boolean to route to the correct endpoint:
```go
func (c *APIClient) PostMarketData(ctx context.Context, data *models.APIRequest, isOpen bool) error {
	url := c.closeURL
	if isOpen {
		url = c.openURL
	}
	// ... rest of the method
}
```

### 3. Analyzer Changes
**File**: `internal/analyzer/analyzer.go`

The `Analyzer` struct now maintains **two Myanmar URLs**:
```go
type Analyzer struct {
	scraper           *scraper.Scraper
	client            *client.APIClient
	calculator        *calculator.Calculator
	lotteryURL        string
	myanmarMorningURL string  // For morning sessions
	myanmarEveningURL string  // For evening sessions
}
```

Constructor updated:
```go
func New(
	scraper *scraper.Scraper,
	client *client.APIClient,
	lotteryURL string,
	myanmarMorningURL string,
	myanmarEveningURL string,
) *Analyzer {
	return &Analyzer{
		scraper:           scraper,
		client:            client,
		calculator:        calculator.New(),
		lotteryURL:        lotteryURL,
		myanmarMorningURL: myanmarMorningURL,
		myanmarEveningURL: myanmarEveningURL,
	}
}
```

The `fetchMyanmarResult` method now chooses the correct URL based on session:
```go
func (a *Analyzer) fetchMyanmarResult(ctx context.Context, session models.SessionState) (string, error) {
	// Choose URL based on session type
	url := a.myanmarEveningURL
	if session.IsMorning {
		url = a.myanmarMorningURL
	}
	
	data, err := a.scraper.FetchJSON(ctx, url)
	// ... rest of the method
}
```

The `Analyze` method passes the `isOpen` flag to the client:
```go
if err := a.client.PostMarketData(ctx, apiReq, session.IsOpen); err != nil {
	return fmt.Errorf("failed to post market data: %w", err)
}
```

### 4. Main Application Changes
**File**: `cmd/analyzer/main.go`

The main function now passes both URLs to the client and analyzer:
```go
apiClient := client.New(
	cfg.Server.StockAPIURL,
	cfg.Server.StockCloseAPIURL,
	cfg.Scraper.GetTimeout(),
	cfg.Scraper.UserAgent,
)

analyzerInstance := analyzer.New(
	scraperClient,
	apiClient,
	cfg.Server.LotteryURL,
	cfg.Server.MyanmarMorningURL,
	cfg.Server.MyanmarEveningURL,
)
```

## API Endpoint Behavior

### Open Sessions (09:50, 14:00)
- Endpoint: `POST /api/market-data-analysis`
- Includes: `highlights` field in the request body
- Myanmar URL: 
  - Morning (09:50): `https://shwemyanmar2d.us/?q=SELECT * FROM dailyresults ORDER BY date DESC`
  - Afternoon (14:00): `https://shwemyanmar2d.us/live.php`

### Close Sessions (12:10, 16:20)
- Endpoint: `POST /api/market-data-close`
- Excludes: `highlights` field from the request body
- Myanmar URL:
  - Morning (12:10): `https://shwemyanmar2d.us/?q=SELECT * FROM dailyresults ORDER BY date DESC`
  - Afternoon (16:20): `https://shwemyanmar2d.us/live.php`

## Session Routing Logic

| Session          | Time  | IsMorning | IsOpen | API Endpoint                  | Myanmar URL          |
|------------------|-------|-----------|--------|-------------------------------|----------------------|
| morning_open     | 09:50 | true      | true   | /api/market-data-analysis     | dailyresults (query) |
| morning_close    | 12:10 | true      | false  | /api/market-data-close        | dailyresults (query) |
| afternoon_open   | 14:00 | false     | true   | /api/market-data-analysis     | live.php             |
| afternoon_close  | 16:20 | false     | false  | /api/market-data-close        | live.php             |

## Testing
To verify the implementation:

1. **Test Open Session**:
```bash
# Should POST to /api/market-data-analysis with highlights field
bin/analyzer -config config/config.yaml
# Wait for 09:50 or 14:00
```

2. **Test Close Session**:
```bash
# Should POST to /api/market-data-close without highlights field
bin/analyzer -config config/config.yaml
# Wait for 12:10 or 16:20
```

3. **Monitor Logs**:
```bash
# Watch for correct endpoint routing
tail -f logs/analyzer.log | grep "POST"
```

## Key Files Modified
- `config/config.yaml` - Added stock_close_api_url, myanmar_morning_url, myanmar_evening_url
- `internal/config/config.go` - Updated ServerConfig struct with new fields
- `internal/client/client.go` - Changed from single baseURL to openURL/closeURL, added isOpen parameter
- `internal/analyzer/analyzer.go` - Updated struct and methods to support two Myanmar URLs and route API calls
- `cmd/analyzer/main.go` - Updated initialization to pass both API URLs and both Myanmar URLs

## Build Verification
```bash
$ make build
Building analyzer...
Build complete: bin/analyzer

$ ls -lh bin/analyzer
-rwxrwxr-x 1 lainlain lainlain 11M Nov  7 01:09 bin/analyzer
```

## Next Steps
1. Deploy and verify with actual backend API
2. Monitor logs to confirm correct endpoint routing
3. Verify Myanmar lottery data is fetched from correct URLs
4. Confirm highlights field is present/absent as expected

## References
- Original B4J code: `thaistockanalysis/Calculate.bas` (PoststockData vs postCloseData methods)
- Configuration: `config/config.yaml`
- API client: `internal/client/client.go`
- Business logic: `internal/analyzer/analyzer.go`
