# Testing Guide for Thai Stock Analyzer

## Current Configuration
- **Timezone**: Asia/Yangon (Myanmar Time, UTC+6:30)
- **Schedule**:
  - Morning Open: 09:50
  - Morning Close: 12:10
  - Afternoon Open: 14:00
  - Afternoon Close: 16:20

## Quick Test Methods

### Method 1: Test with Near-Future Time (RECOMMENDED)

1. **Check current Myanmar time**:
```bash
TZ=Asia/Yangon date "+%H:%M:%S"
```

2. **Edit config to run in 2 minutes**:
```bash
# If current time is 20:52, set to 20:54
nano config/config.yaml
# Change morning_open to "20:54:00"
```

3. **Run the application**:
```bash
./bin/analyzer -config config/config.yaml
```

4. **Watch the logs** - you should see:
```
INFO Successfully processed and posted data session=morning_open
```

### Method 2: Test All Four Sessions

Set times to trigger every 5 minutes for testing:

```yaml
schedule:
  morning_open: "20:55:00"      # Test OPEN with highlights
  morning_close: "21:00:00"     # Test CLOSE without highlights
  afternoon_open: "21:05:00"    # Test OPEN with highlights
  afternoon_close: "21:10:00"   # Test CLOSE without highlights
  timezone: "Asia/Yangon"
```

### Method 3: Manual Test with Docker

```bash
# Build and run
docker-compose up --build

# In another terminal, watch logs
docker-compose logs -f
```

## Expected Behavior

### When Job Triggers:

#### ✅ Morning/Afternoon OPEN (09:50 / 14:00)
```
1. Scrape Thai lottery from thailottery.info
2. Fetch Myanmar lottery from:
   - Morning: dailyresults (SQL query)
   - Afternoon: live.php
3. Calculate predictions using 6 algorithms
4. POST to: http://localhost:7777/api/market-data-analysis
5. Body INCLUDES: "highlights" field
```

#### ✅ Morning/Afternoon CLOSE (12:10 / 16:20)
```
1. Scrape Thai lottery from thailottery.info
2. Fetch Myanmar lottery from:
   - Morning: dailyresults (SQL query)
   - Afternoon: live.php
3. Calculate predictions using 6 algorithms
4. POST to: http://localhost:7777/api/market-data-close
5. Body EXCLUDES: "highlights" field (key difference!)
```

## Verification Checklist

### ✅ Before Running
- [ ] Backend API is running on port 7777
- [ ] Both endpoints exist:
  - `POST /api/market-data-analysis` (for OPEN)
  - `POST /api/market-data-close` (for CLOSE)
- [ ] Myanmar lottery sites are accessible
- [ ] Thai lottery site is accessible

### ✅ During Execution
- [ ] Cron scheduler starts successfully
- [ ] Jobs are scheduled at correct times
- [ ] Application logs show "Scheduled job" messages
- [ ] Application doesn't crash

### ✅ When Job Triggers
- [ ] Log shows "Starting analysis" for correct session
- [ ] Thai lottery data scraped successfully
- [ ] Myanmar lottery data fetched from correct URL
- [ ] Predictions calculated
- [ ] API POST succeeds (200 OK)
- [ ] Correct endpoint used based on session type

## Testing the Two-Endpoint Architecture

### Test OPEN Session (with highlights)
1. Set `morning_open: "20:55:00"` (or current time + 2 min)
2. Run application
3. Watch logs for:
```
INFO POST to /api/market-data-analysis
INFO Request includes highlights field
```

### Test CLOSE Session (without highlights)
1. Set `morning_close: "21:00:00"` (or current time + 2 min)
2. Run application  
3. Watch logs for:
```
INFO POST to /api/market-data-close
INFO Request excludes highlights field
```

## Sample Test Sequence

**Current time: 20:52**

```yaml
# config/config.yaml
schedule:
  morning_open: "20:54:00"      # In 2 minutes - test OPEN endpoint
  morning_close: "20:56:00"     # In 4 minutes - test CLOSE endpoint
  afternoon_open: "20:58:00"    # In 6 minutes - test OPEN endpoint
  afternoon_close: "21:00:00"   # In 8 minutes - test CLOSE endpoint
  timezone: "Asia/Yangon"
```

**Run**:
```bash
./bin/analyzer -config config/config.yaml
```

**Expected Output**:
```
INFO Application started successfully
INFO Scheduled job next_run=2025-11-07T20:54:00+06:30
INFO Scheduled job next_run=2025-11-07T20:56:00+06:30
INFO Scheduled job next_run=2025-11-07T20:58:00+06:30
INFO Scheduled job next_run=2025-11-07T21:00:00+06:30

# At 20:54
INFO Starting analysis session=morning_open
INFO Successfully scraped lottery data
INFO Successfully fetched Myanmar result
INFO Successfully processed and posted data

# At 20:56
INFO Starting analysis session=morning_close
INFO Successfully scraped lottery data
INFO Successfully fetched Myanmar result
INFO Successfully processed and posted data

# ... and so on
```

## Troubleshooting

### Issue: "No jobs scheduled"
- Check timezone is correct: `Asia/Yangon`
- Check time format: `HH:MM:SS` (24-hour)

### Issue: "Failed to scrape lottery data"
- Check internet connection
- Verify thailottery.info is accessible
- Check Myanmar lottery URLs are accessible

### Issue: "Failed to post market data"
- Verify backend API is running
- Check API URLs in config.yaml
- Test endpoints manually:
```bash
curl -X POST http://localhost:7777/api/market-data-analysis
curl -X POST http://localhost:7777/api/market-data-close
```

### Issue: "Wrong endpoint called"
- Check session.IsOpen flag in logs
- Verify client.New() receives both URLs
- Check analyzer.Analyze() passes isOpen parameter

## Production Schedule (Restore After Testing)

```yaml
schedule:
  morning_open: "09:50:00"
  morning_close: "12:10:00"
  afternoon_open: "14:00:00"
  afternoon_close: "16:20:00"
  timezone: "Asia/Yangon"
```

## Quick Commands

```bash
# Check current Myanmar time
TZ=Asia/Yangon date

# Build application
make build

# Run application
./bin/analyzer

# Run with custom config
./bin/analyzer -config custom.yaml

# View logs (if file logging enabled)
tail -f logs/analyzer.log

# Test API endpoints
curl -X POST http://localhost:7777/api/market-data-analysis
curl -X POST http://localhost:7777/api/market-data-close

# Run tests
make test

# Clean and rebuild
make clean && make build
```

## Success Criteria

✅ Application starts without errors
✅ Jobs scheduled at correct times in Myanmar timezone
✅ Jobs trigger at scheduled times
✅ Thai lottery data scraped successfully
✅ Myanmar lottery data fetched from correct URL (based on isMorning)
✅ Predictions calculated correctly
✅ API POST to correct endpoint (based on isOpen)
✅ OPEN sessions include highlights field
✅ CLOSE sessions exclude highlights field
✅ No crashes or panics
✅ Logs are clear and informative

## Next Steps After Successful Test

1. ✅ Restore production schedule times
2. ✅ Update backend API URL from localhost to production
3. ✅ Deploy to production server
4. ✅ Set up monitoring and alerting
5. ✅ Schedule regular health checks

---

**Everything is ready to test!** Just change the times in `config/config.yaml` to current time + 2 minutes and run `./bin/analyzer` 🚀
