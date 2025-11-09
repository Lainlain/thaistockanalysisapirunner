# Thai Stock Analyzer - Complete Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                           THAI STOCK ANALYZER (Go)                              │
│                          Myanmar Time (UTC+6:30)                                │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────────┐
│                              CRON SCHEDULER                                     │
│                                                                                 │
│  ┌─────────────┐  ┌──────────────┐  ┌──────────────┐  ┌───────────────┐      │
│  │ Morning     │  │ Morning      │  │ Afternoon    │  │ Afternoon     │      │
│  │ OPEN        │  │ CLOSE        │  │ OPEN         │  │ CLOSE         │      │
│  │ 09:50       │  │ 12:10        │  │ 14:00        │  │ 16:20         │      │
│  └─────────────┘  └──────────────┘  └──────────────┘  └───────────────┘      │
│       ↓                 ↓                  ↓                   ↓               │
│  isMorning=T       isMorning=T       isMorning=F        isMorning=F           │
│  isOpen=T          isOpen=F          isOpen=T           isOpen=F              │
└─────────────────────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              ANALYZER.Analyze()                                 │
│                                                                                 │
│  Step 1: Scrape Thai Lottery                                                   │
│  ┌────────────────────────────────────────────────────────────────┐            │
│  │ URL: https://www.thailottery.info/                             │            │
│  │ Extract: Date, firstNum, secondNum, set, change                │            │
│  └────────────────────────────────────────────────────────────────┘            │
│                              ↓                                                  │
│  Step 2: Fetch Myanmar Lottery (URL based on isMorning)                        │
│  ┌────────────────────────────────────────────────────────────────┐            │
│  │ IF isMorning == TRUE:                                          │            │
│  │   URL: https://shwemyanmar2d.us/?q=SELECT...dailyresults       │            │
│  │   Extract: result_430 field                                    │            │
│  │ ELSE:                                                           │            │
│  │   URL: https://shwemyanmar2d.us/live.php                       │            │
│  │   Extract: result_1200 field                                   │            │
│  └────────────────────────────────────────────────────────────────┘            │
│                              ↓                                                  │
│  Step 3: Calculate Predictions (6 algorithms)                                  │
│  ┌────────────────────────────────────────────────────────────────┐            │
│  │ 1. Add7AndReturnLastDigit()                                    │            │
│  │ 2. DigitSumMod10()                                             │            │
│  │ 3. GenerateThreeGradeIDs()                                     │            │
│  │ 4. MostFrequentDigit()                                         │            │
│  │ 5. CombineDigitWithList()                                      │            │
│  │ 6. AdjustDouble()                                              │            │
│  │ → Generates: text1, text2 predictions                          │            │
│  └────────────────────────────────────────────────────────────────┘            │
│                              ↓                                                  │
│  Step 4: Build API Request                                                     │
│  ┌────────────────────────────────────────────────────────────────┐            │
│  │ IF isOpen == TRUE:                                             │            │
│  │   Include: highlights field (e.g., "12,34,56")                 │            │
│  │ ELSE:                                                           │            │
│  │   Exclude: highlights field                                    │            │
│  └────────────────────────────────────────────────────────────────┘            │
│                              ↓                                                  │
│  Step 5: POST to API (endpoint based on isOpen)                                │
│  ┌────────────────────────────────────────────────────────────────┐            │
│  │ IF isOpen == TRUE:                                             │            │
│  │   POST → http://localhost:7777/api/market-data-analysis        │            │
│  │   Body: { ..., highlights: "12,34,56" }                        │            │
│  │ ELSE:                                                           │            │
│  │   POST → http://localhost:7777/api/market-data-close           │            │
│  │   Body: { ... } (no highlights field)                          │            │
│  └────────────────────────────────────────────────────────────────┘            │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────────┐
│                         COMPLETE SESSION FLOW                                   │
└─────────────────────────────────────────────────────────────────────────────────┘

┌──────────────────┬────────┬───────────┬────────┬──────────────────┬──────────────┬─────────────┐
│ Session          │ Time   │ IsMorning │ IsOpen │ API Endpoint     │ Myanmar URL  │ Highlights  │
├──────────────────┼────────┼───────────┼────────┼──────────────────┼──────────────┼─────────────┤
│ morning_open     │ 09:50  │ ✅ TRUE   │ ✅ TRUE│ /market-data-    │ dailyresults │ ✅ INCLUDED │
│                  │        │           │        │ analysis         │ (SQL query)  │             │
├──────────────────┼────────┼───────────┼────────┼──────────────────┼──────────────┼─────────────┤
│ morning_close    │ 12:10  │ ✅ TRUE   │ ❌ FALSE│ /market-data-   │ dailyresults │ ❌ EXCLUDED │
│                  │        │           │        │ close            │ (SQL query)  │             │
├──────────────────┼────────┼───────────┼────────┼──────────────────┼──────────────┼─────────────┤
│ afternoon_open   │ 14:00  │ ❌ FALSE  │ ✅ TRUE│ /market-data-    │ live.php     │ ✅ INCLUDED │
│                  │        │           │        │ analysis         │              │             │
├──────────────────┼────────┼───────────┼────────┼──────────────────┼──────────────┼─────────────┤
│ afternoon_close  │ 16:20  │ ❌ FALSE  │ ❌ FALSE│ /market-data-   │ live.php     │ ❌ EXCLUDED │
│                  │        │           │        │ close            │              │             │
└──────────────────┴────────┴───────────┴────────┴──────────────────┴──────────────┴─────────────┘

┌─────────────────────────────────────────────────────────────────────────────────┐
│                          DATA FLOW EXAMPLE                                      │
└─────────────────────────────────────────────────────────────────────────────────┘

Example: Morning OPEN Session (09:50)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

1. Thai Lottery Scraper
   ↓ GET https://www.thailottery.info/
   ↓ Extract: firstNum="123456", secondNum="789012", set="1234.56", change="+10.5"

2. Myanmar Lottery Scraper (isMorning=TRUE → use dailyresults)
   ↓ GET https://shwemyanmar2d.us/?q=SELECT * FROM dailyresults ORDER BY date DESC
   ↓ Extract: result_430="78"

3. Calculator (6 algorithms)
   ↓ Input: previousResult="78", firstNum="123456", secondNum="789012"
   ↓ Output: text1="12,34,56,78", text2="23,45,67,89"

4. API Request Builder (isOpen=TRUE → include highlights)
   ↓ Build JSON: {
   ↓   "date": "2025-11-07",
   ↓   "firstNum": "123456",
   ↓   "secondNum": "789012",
   ↓   "set": "1234.56",
   ↓   "change": "+10.5",
   ↓   "highlights": "12,34,56",      ← ONLY in OPEN sessions
   ↓   "text1": "12,34,56,78",
   ↓   "text2": "23,45,67,89"
   ↓ }

5. API Client (isOpen=TRUE → use openURL)
   ↓ POST http://localhost:7777/api/market-data-analysis
   ↓ Response: 200 OK

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Example: Morning CLOSE Session (12:10)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

1. Thai Lottery Scraper
   ↓ GET https://www.thailottery.info/
   ↓ Extract: firstNum="234567", secondNum="890123", set="2345.67", change="-5.2"

2. Myanmar Lottery Scraper (isMorning=TRUE → use dailyresults)
   ↓ GET https://shwemyanmar2d.us/?q=SELECT * FROM dailyresults ORDER BY date DESC
   ↓ Extract: result_430="89"

3. Calculator (6 algorithms)
   ↓ Input: previousResult="89", firstNum="234567", secondNum="890123"
   ↓ Output: text1="23,45,67,89", text2="34,56,78,90"

4. API Request Builder (isOpen=FALSE → exclude highlights)
   ↓ Build JSON: {
   ↓   "date": "2025-11-07",
   ↓   "firstNum": "234567",
   ↓   "secondNum": "890123",
   ↓   "set": "2345.67",
   ↓   "change": "-5.2",
   ↓   // NO highlights field!        ← Key difference
   ↓   "text1": "23,45,67,89",
   ↓   "text2": "34,56,78,90"
   ↓ }

5. API Client (isOpen=FALSE → use closeURL)
   ↓ POST http://localhost:7777/api/market-data-close
   ↓ Response: 200 OK

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

┌─────────────────────────────────────────────────────────────────────────────────┐
│                           PROJECT STRUCTURE                                     │
└─────────────────────────────────────────────────────────────────────────────────┘

thai-stock-analyzer-go/
├── cmd/
│   └── analyzer/
│       └── main.go                    ← Application entry point
├── internal/
│   ├── analyzer/
│   │   └── analyzer.go                ← Core business logic orchestration
│   ├── calculator/
│   │   ├── calculator.go              ← 6 mathematical algorithms
│   │   └── calculator_test.go         ← Unit tests (6/6 passing)
│   ├── client/
│   │   └── client.go                  ← Dual-endpoint HTTP client
│   ├── config/
│   │   └── config.go                  ← Configuration management
│   ├── logger/
│   │   └── logger.go                  ← Structured logging (zerolog)
│   ├── models/
│   │   └── models.go                  ← Data structures
│   ├── scheduler/
│   │   └── scheduler.go               ← Cron-based job scheduler
│   └── scraper/
│       └── scraper.go                 ← Web scraping (goquery)
├── config/
│   └── config.yaml                    ← Application configuration
├── bin/
│   └── analyzer                       ← Compiled binary (11MB)
├── Dockerfile                         ← Docker containerization
├── docker-compose.yml                 ← Docker Compose setup
├── Makefile                           ← Build automation
├── go.mod                             ← Go module definition
├── README.md                          ← Project documentation
├── QUICKSTART.md                      ← Quick start guide
├── MIGRATION_SUMMARY.md               ← B4J → Go migration notes
├── SCHEDULE_UPDATE.md                 ← Schedule change documentation
├── TWO_ENDPOINT_ARCHITECTURE.md       ← Dual endpoint architecture guide
└── TWO_ENDPOINT_SUMMARY.md            ← Implementation summary

┌─────────────────────────────────────────────────────────────────────────────────┐
│                           DEPENDENCIES                                          │
└─────────────────────────────────────────────────────────────────────────────────┘

• Go 1.23+
• github.com/PuerkitoBio/goquery v1.10.3    ← HTML parsing
• github.com/robfig/cron/v3 v3.0.1          ← Cron scheduling
• github.com/rs/zerolog v1.34.0             ← Structured logging
• github.com/spf13/viper v1.21.0            ← Configuration management

┌─────────────────────────────────────────────────────────────────────────────────┐
│                          KEY ALGORITHMS                                         │
└─────────────────────────────────────────────────────────────────────────────────┘

1. Add7AndReturnLastDigit(num int) int
   → Adds 7 to number, returns last digit

2. DigitSumMod10(num int) int
   → Sums all digits, returns modulo 10

3. GenerateThreeGradeIDs(digitSum int) []int
   → Generates 3 grade IDs based on digit sum

4. MostFrequentDigit(num string) int
   → Finds most frequent digit in string

5. CombineDigitWithList(digit int, ids []int) []string
   → Combines digit with list of IDs

6. AdjustDouble(nums []string) []string
   → Adjusts double-digit numbers

┌─────────────────────────────────────────────────────────────────────────────────┐
│                          RUNNING THE APPLICATION                                │
└─────────────────────────────────────────────────────────────────────────────────┘

# Development
make build          # Build binary
make test           # Run unit tests
make run            # Run application
make clean          # Clean build artifacts

# Docker
docker-compose up -d        # Start in background
docker-compose logs -f      # View logs
docker-compose down         # Stop

# Production
./bin/analyzer -config config/config.yaml

# Custom config
./bin/analyzer -config /path/to/custom/config.yaml
