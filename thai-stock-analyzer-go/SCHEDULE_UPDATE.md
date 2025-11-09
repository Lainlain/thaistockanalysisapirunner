# Schedule Configuration Changes

## Updated Settings

### Timezone Change
- **Old**: `Asia/Bangkok` (ICT - Indochina Time)
- **New**: `Asia/Yangon` (MMT - Myanmar Time)

### Market Session Times

| Session          | Old Time (Bangkok) | New Time (Yangon) | Change |
|------------------|-------------------|-------------------|---------|
| Morning Open     | 09:32:00          | 09:50:00          | +18 min |
| Morning Close    | 12:03:00          | 12:10:00          | +7 min  |
| Afternoon Open   | 13:33:00          | 14:00:00          | +27 min |
| Afternoon Close  | 16:13:00          | 16:20:00          | +7 min  |

## Files Updated

✅ **config/config.yaml** - Main configuration file  
✅ **.env.example** - Environment variable template  
✅ **README.md** - Documentation (2 locations)  
✅ **QUICKSTART.md** - Quick start guide (2 locations)  
✅ **MIGRATION_SUMMARY.md** - Migration summary (2 locations)  
✅ **Dockerfile** - Docker timezone setting  
✅ **docker-compose.yml** - Docker Compose timezone  
✅ **internal/config/config.go** - Default timezone in code  

## Current Configuration

```yaml
schedule:
  # Myanmar stock market trading hours (MMT timezone)
  morning_open: "09:50:00"
  morning_close: "12:10:00"
  afternoon_open: "14:00:00"
  afternoon_close: "16:20:00"
  timezone: "Asia/Yangon"
```

## Application Behavior

The application will now:

1. **Use Myanmar Time (MMT)** - UTC+6:30
2. **Run scheduled jobs** at the new times:
   - 🕐 **09:50 AM** - Morning market opens
   - 🕐 **12:10 PM** - Morning market closes
   - 🕐 **02:00 PM** - Afternoon market opens
   - 🕐 **04:20 PM** - Afternoon market closes

## Verification

Build completed successfully:
```bash
✅ Application rebuilt with new schedule
✅ Binary: bin/analyzer (11MB)
✅ All configurations updated
```

## Testing the Schedule

To verify the schedule is working:

```bash
# Run the application
./bin/analyzer

# You should see log output like:
# {"level":"info","message":"Scheduled job","job":"Morning Open","time":"09:50:00"}
# {"level":"info","message":"Scheduled job","job":"Morning Close","time":"12:10:00"}
# {"level":"info","message":"Scheduled job","job":"Afternoon Open","time":"14:00:00"}
# {"level":"info","message":"Scheduled job","job":"Afternoon Close","time":"16:20:00"}
```

## Environment Variable Override

You can still override via environment variables:

```bash
export SCHEDULE_MORNING_OPEN=09:50:00
export SCHEDULE_MORNING_CLOSE=12:10:00
export SCHEDULE_AFTERNOON_OPEN=14:00:00
export SCHEDULE_AFTERNOON_CLOSE=16:20:00
export SCHEDULE_TIMEZONE=Asia/Yangon

./bin/analyzer
```

## Docker Deployment

Docker containers will automatically use Asia/Yangon timezone:

```bash
docker-compose up -d
# Containers will use MMT timezone
```

---

**All schedule changes applied successfully!** ✅

The application is now configured for Myanmar market hours in Yangon timezone.
