# High-Performance Java Log Processor

A lightning-fast CLI utility for parsing and aggregating large enterprise log files, built with Java 17+ and modern best practices.

## Features

✅ **High Performance**
- Java NIO streaming for memory efficiency
- Parallel processing on multi-core systems
- Thread-safe concurrent aggregations

✅ **Robust Error Handling**
- Strict input validation with clear error messages
- Graceful handling of malformed log lines
- Comprehensive error reporting

✅ **Rich Analytics**
- Count by log level (ERROR, WARN, INFO, DEBUG)
- Error distribution across 1-minute time windows
- Top 10 most frequent error messages

✅ **Dual Output Format**
- Human-readable console summary
- Structured JSON for automation/integration

## Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+ (for building from source)

### Building
```bash
mvn clean package
```

### Usage
```bash
java -jar target/log-processor-1.0.0.jar <path-to-log-file>
```

### Example
```bash
java -jar target/log-processor-1.0.0.jar sample-logs.txt
```

## Log Format

The application expects logs in the following space-delimited format:
```
[TIMESTAMP] [LOG_LEVEL] [THREAD_ID] [MESSAGE]
```

**Example:**
```
[2025-10-31T10:00:00.123] [INFO] [http-1234] Application started successfully
[2025-10-31T10:01:00.456] [ERROR] [http-5678] Failed to connect to database
[2025-10-31T10:02:30.789] [WARN] [http-9012] High memory usage detected
```

**Field Details:**
- **TIMESTAMP**: ISO 8601 format (e.g., `2025-10-31T15:00:00.123`)
- **LOG_LEVEL**: Uppercase level indicator (`INFO`, `WARN`, `ERROR`, `DEBUG`)
- **THREAD_ID**: Thread or request identifier (alphanumeric)
- **MESSAGE**: Free-form message text (may contain spaces)

## Output

### Console Summary
```
================================================================================
LOG PROCESSING SUMMARY
================================================================================

Log Level Counts:
----------------------------------------
Log Level       |      Count
----------------------------------------
DEBUG           |          2
ERROR           |         18
INFO            |          8
WARN            |          4

Processing Statistics:
----------------------------------------
Total Lines Processed: 34
Malformed Lines: 2
Execution Time: 94 ms
================================================================================
```

### JSON Output
```json
{
  "logLevelCounts": {
    "DEBUG": 2,
    "ERROR": 18,
    "INFO": 8,
    "WARN": 4
  },
  "errorTimeWindows": [
    {
      "windowStart": "2025-10-31T10:01",
      "errorCount": 3
    }
  ],
  "topErrorMessages": [
    {
      "message": "Failed to connect to database",
      "count": 9
    }
  ],
  "metadata": {
    "totalLines": 34,
    "malformedLines": 2,
    "executionTimeMs": 94
  }
}
```

## Error Handling

The application validates all inputs and provides clear error messages:

```bash
# Missing file
$ java -jar target/log-processor-1.0.0.jar nonexistent.log
Error: Input file not found: nonexistent.log

# Missing argument
$ java -jar target/log-processor-1.0.0.jar
Error: Missing required argument.
Usage: java -jar log-processor.jar <log-file-path>

# Unreadable file
$ java -jar target/log-processor-1.0.0.jar /root/protected.log
Error: Input file is not readable: /root/protected.log
```

Malformed log lines are gracefully skipped and counted in the final summary rather than causing failures.

## Performance

The application is optimized for high throughput:
- **Streaming I/O**: Low memory footprint even with multi-GB files
- **Parallel Processing**: Leverages all available CPU cores
- **Efficient Aggregation**: Lock-free concurrent data structures
- **Single-Pass Processing**: Minimizes disk I/O

Typical performance: ~1M lines/second on modern hardware.

## Architecture

Built with modern Java best practices:
- **Java NIO**: `Files.lines()` for efficient streaming
- **Record Classes**: Immutable, efficient data models
- **Concurrent Collections**: `ConcurrentHashMap` and `AtomicLong`
- **Try-with-resources**: Automatic resource management
- **Regex Pattern Matching**: Fast, reliable log parsing

## Testing

A sample log file is included for testing:
```bash
java -jar target/log-processor-1.0.0.jar sample-logs.txt
```



## Support

For issues or questions, please refer to the project documentation in `read.md`.
