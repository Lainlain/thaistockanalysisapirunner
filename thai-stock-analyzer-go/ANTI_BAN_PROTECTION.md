# Anti-Ban Protection Features

## Overview
This application implements triple-layer anti-ban protection to avoid IP blocking when scraping lottery data from lottosociety.com.

## Protection Layers

### 1. Random Schedule Delays (0-120 seconds)
- **Purpose**: Makes job execution times unpredictable
- **How it works**: Before each scheduled job executes, a random delay of 0-120 seconds is added
- **Configuration**: `schedule.random_delay_seconds: 120` in `config/config.yaml`
- **Example**: If job is scheduled at 09:50:00, it will actually run anywhere between 09:50:00 and 09:52:00

### 2. User-Agent Rotation
- **Purpose**: Simulates different browsers/devices accessing the site
- **How it works**: Each HTTP request randomly selects from 5 different User-Agent strings
- **Configuration**: `scraper.user_agents` array in `config/config.yaml`
- **Available User-Agents**:
  1. Chrome on Windows 10
  2. Chrome on macOS
  3. Firefox on Windows 10
  4. Safari on macOS
  5. Chrome on Ubuntu Linux

### 3. Random Request Delays (3-8 seconds)
- **Purpose**: Mimics human-like browsing behavior between page requests
- **How it works**: Before each HTTP request, a random delay of 3-8 seconds is added
- **Configuration**: 
  - `scraper.request_delay_min_seconds: 3`
  - `scraper.request_delay_max_seconds: 8`

## Configuration

### config/config.yaml
```yaml
schedule:
  morning_open: "09:50:00"
  morning_close: "12:10:00"
  afternoon_open: "14:00:00"
  afternoon_close: "16:20:00"
  timezone: "Asia/Yangon"
  random_delay_seconds: 120  # Add 0-120 seconds before job execution

scraper:
  retry_attempts: 3
  retry_delay_seconds: 2
  timeout_seconds: 30
  request_delay_min_seconds: 3  # Minimum delay between requests
  request_delay_max_seconds: 8   # Maximum delay between requests
  user_agents:
    - "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
    - "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
    - "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:121.0) Gecko/20100101 Firefox/121.0"
    - "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.1 Safari/605.1.15"
    - "Mozilla/5.0 (X11; Ubuntu; Linux x86_64; rv:121.0) Gecko/20100101 Firefox/121.0"
```

## How It Works Together

### Example: Morning Open Job at 09:50:00

1. **Scheduled Time**: 09:50:00
2. **Random Schedule Delay**: Adds 73 seconds (random 0-120s)
   - Actual execution starts at 09:51:13
3. **First HTTP Request** (Fetch lottery topics):
   - Random User-Agent selected: Chrome on Windows
   - Random request delay: 5.8 seconds
   - Request sent at 09:51:18.8
4. **Second HTTP Request** (Fetch topic data):
   - Random User-Agent selected: Safari on macOS (different from first!)
   - Random request delay: 4.2 seconds
   - Request sent at 09:51:23
5. **Third HTTP Request** (POST to API):
   - Random User-Agent selected: Firefox on Windows
   - Request sent immediately (no delay for API POST)

### Daily Pattern Variation
With this setup, the daily execution pattern looks completely random:

| Day | Scheduled | Actual Execution | User-Agent Sequence |
|-----|-----------|------------------|---------------------|
| Mon | 09:50:00  | 09:51:45         | Chrome → Firefox → Safari |
| Tue | 09:50:00  | 09:50:32         | Safari → Chrome → Firefox |
| Wed | 09:50:00  | 09:51:58         | Firefox → Safari → Chrome |
| Thu | 09:50:00  | 09:50:08         | Chrome → Chrome → Safari |
| Fri | 09:50:00  | 09:51:20         | Safari → Firefox → Firefox |

## Log Examples

### Normal Operation
```
10:51:13 ℹ️ Waiting random delay before job - job: Morning Open, delay: 1m13s
10:51:13 ℹ️ Executing scheduled job - job: Morning Open
10:51:13 🔍 Starting analysis - session: Morning Open
```

### Debug Mode (shows delays)
```
10:51:18 🐛 Adding random delay - delay: 5.8s
10:51:24 🐛 Adding random delay - delay: 4.2s
```

## Effectiveness

### Without Anti-Ban Protection
- Fixed schedule times (easily detected as bot)
- Same User-Agent every request (obvious automation)
- No delays between requests (inhuman speed)
- **Result**: IP banned after 1-2 days

### With Triple Protection
- Unpredictable execution times (±2 minutes variation)
- Different User-Agents rotating (looks like multiple users)
- Human-like delays (3-8 seconds thinking time)
- **Result**: Mimics natural human browsing behavior

## Monitoring

The application logs show:
- When random delays are applied
- Which User-Agent is selected (in debug mode)
- Overall request timing

Example log output:
```
09:51:13 ⏰ Running...
09:51:13 ℹ️ Waiting random delay before job - job: Morning Open, delay: 1m13s
09:51:13 ℹ️ Executing scheduled job - job: Morning Open
09:51:13 🔍 Starting analysis - session: Morning Open
09:51:23 📊 Processing lottery data - set_value: 1234.56, change: +12.34
09:51:23 ✅ Data posted successfully - api: https://thaistockanalysis.com/api/market-data-analysis
09:51:23 ℹ️ Job completed successfully - job: Morning Open
```

## Customization

### To adjust randomness:
1. **More variation in schedule**: Increase `random_delay_seconds` (max 300 for ±5 minutes)
2. **Longer delays between requests**: Increase `request_delay_max_seconds`
3. **Add more User-Agents**: Add additional browser strings to the array
4. **Reduce delays**: Decrease the values (but increases ban risk)

### Warning
- Don't set delays too low (< 2 seconds) - looks robotic
- Don't use only 1-2 User-Agents - too predictable
- Don't disable random schedule delays - creates fixed patterns

## Technical Implementation

- **Random number generation**: Each scraper/scheduler has its own `math/rand` instance
- **Seeding**: Uses `time.Now().UnixNano()` for true randomness
- **User-Agent selection**: `rand.Intn(len(userAgents))` for uniform distribution
- **Delay calculation**: `min + rand.Int63n(max - min)` for uniform range
