# Quick Test Guide

## Clean Log Output
The logs now show in clean format:
```
09:50:03 ⏰ Running...
09:50:13 ⏰ Running...
09:50:23 ⏰ Running...
```

## Current Schedule (Myanmar Time)
- **Morning Open**: 09:50:00 (triggers job)
- **Morning Close**: 12:10:00 (triggers job)
- **Afternoon Open**: 14:00:00 (triggers job)
- **Afternoon Close**: 16:20:00 (triggers job)

## To Test NOW

### Current time: 09:49:04
The morning_open job will trigger in **56 seconds** at 09:50:00!

### Run the application:
```bash
cd /home/lainlain/Desktop/stockapirunner/thai-stock-analyzer-go
./bin/analyzer
```

### What you'll see:
```
09:49:04 Starting Thai Stock Analyzer
09:49:04 Scheduled job (Morning Open at 09:50:00)
09:49:04 Scheduled job (Morning Close at 12:10:00)
09:49:04 Scheduled job (Afternoon Open at 14:00:00)
09:49:04 Scheduled job (Afternoon Close at 16:20:00)
09:49:04 Application started successfully
09:49:14 ⏰ Running...
09:49:24 ⏰ Running...
09:49:34 ⏰ Running...
09:49:44 ⏰ Running...
09:49:54 ⏰ Running...
09:50:00 🚀 Executing scheduled job (Morning Open)
09:50:00 Starting analysis session=morning_open
09:50:01 Successfully scraped lottery data
09:50:02 Successfully fetched Myanmar result
09:50:03 Successfully processed and posted data
09:50:03 Job completed successfully
09:50:04 ⏰ Running...
09:50:14 ⏰ Running...
```

## Important Notes

1. **Timer shows every 10 seconds**: You'll see "⏰ Running..." every 10 seconds
2. **Jobs trigger at EXACT time**: The cron job fires at exactly HH:MM:00 (on the 00 second)
3. **Next run times**: After startup, check the "next_run" times in the logs
4. **Clean format**: Only time and message shown (no JSON clutter)

## If you miss the 09:50 run:
The next scheduled run will be at **12:10:00** (morning close session).

Or you can change the time in `config/config.yaml` to test immediately:
```yaml
# Change to current time + 1 minute
morning_open: "09:50:00"  # Change to "09:51:00" if current time is 09:50:xx
```

Then restart the application.
