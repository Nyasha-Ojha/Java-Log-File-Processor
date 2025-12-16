# High-Performance Java Log Processor

## Overview
A high-performance Java 17+ CLI utility for parsing and aggregating large enterprise log files using modern Java best practices, NIO streams, and parallel processing.

## Project Purpose
This application efficiently processes large log files with a custom space-delimited format and performs three critical aggregations:
1. Count by Log Level (ERROR, WARN, INFO, DEBUG)
2. Error Count per Time Window (1-minute buckets)
3. Top 10 Error Messages

## Current State
- **Version**: 1.0.0
- **Build Status**: Successfully compiled and tested
- **Java Version**: Java 19 (GraalVM)
- **Build Tool**: Maven 3.8.6

## Recent Changes (October 31, 2025)
- Initial project setup with Maven configuration
- Implemented all core features:
  - CLI argument parsing with strict validation
  - Efficient NIO-based log file parsing with Files.lines()
  - Parallel stream processing with thread-safe aggregations
  - Malformed line handling and reporting
  - Dual output format (console table + JSON)
- Created sample log file for testing
- All tests passing successfully

## Project Architecture

### Package Structure
```
com.logprocessor/
├── Application.java              # Main entry point
├── cli/
│   └── ArgumentParser.java       # CLI argument validation
├── parser/
│   └── LogParser.java            # Log line parsing with regex
├── aggregator/
│   ├── LogProcessor.java         # Main processing engine with NIO
│   └── LogAggregator.java        # Thread-safe aggregation logic
├── model/
│   ├── LogEntry.java             # Immutable log entry record
│   ├── AggregationResult.java   # Complete result data
│   ├── TimeWindowData.java      # Time window bucket data
│   └── ErrorMessageCount.java   # Error message frequency data
└── util/
    └── OutputFormatter.java      # Console and JSON output
```

### Key Design Decisions

#### Performance Optimizations
- **Java NIO**: Uses `Files.lines()` for memory-efficient streaming
- **Parallel Streams**: Leverages multi-core processing for large files
- **Thread-Safe Collections**: `ConcurrentHashMap` and `AtomicLong` for safe concurrent aggregation
- **Record Classes**: Immutable data structures with minimal overhead

#### Resource Management
- **Try-with-resources**: Automatic stream closure prevents resource leaks
- **Stream Pipeline**: Single-pass processing minimizes I/O operations

#### Error Handling
- **Strict Input Validation**: File existence, readability, and format checks
- **Graceful Degradation**: Malformed lines are skipped and counted, not fatal
- **Clear Error Messages**: User-friendly error reporting with proper exit codes

### Log Format
```
[TIMESTAMP] [LOG_LEVEL] [THREAD_ID] [MESSAGE]
```

**Example:**
```
[2025-10-31T10:00:00.123] [ERROR] [http-1234] Failed to connect to database
```

**Field Specifications:**
- `TIMESTAMP`: ISO 8601 format (e.g., 2025-10-31T15:00:00.123)
- `LOG_LEVEL`: Uppercase (INFO, WARN, ERROR, DEBUG)
- `THREAD_ID`: Alphanumeric string (e.g., http-1234)
- `MESSAGE`: Free-form text (can contain spaces)

## Build and Run Instructions

### Build the Project
```bash
mvn clean package
```

This creates an executable JAR at `target/log-processor-1.0.0.jar`

### Run the Application
```bash
java -jar target/log-processor-1.0.0.jar <path-to-log-file>
```

**Example:**
```bash
java -jar target/log-processor-1.0.0.jar sample-logs.txt
```

### Using the Workflow
A pre-configured workflow is available that runs the processor on the sample log file:
```bash
# The workflow "run-log-processor" demonstrates the application
```

## Output Format

### Console Summary
Human-readable table showing:
- Log level counts
- Total lines processed
- Malformed lines count
- Execution time in milliseconds

### JSON Output
Complete structured data including:
- `logLevelCounts`: Map of log levels to counts
- `errorTimeWindows`: Array of 1-minute time buckets with error counts
- `topErrorMessages`: Top 10 most frequent error messages with counts
- `metadata`: Processing statistics (total lines, malformed lines, execution time)

## Dependencies
- **Gson 2.10.1**: JSON serialization
- **Java 17+**: Required for record classes and modern language features
- **Maven**: Build and dependency management

## Testing
A sample log file (`sample-logs.txt`) is provided with:
- 32 valid log entries
- 2 malformed lines
- Multiple log levels (INFO, WARN, ERROR, DEBUG)
- Errors distributed across multiple time windows
- Various error message patterns for top-10 aggregation

## Performance Characteristics
- **I/O**: Java NIO with buffered streaming
- **Concurrency**: Parallel streams on multi-core systems
- **Memory**: Constant memory for line processing, linear for aggregations
- **Thread Safety**: All aggregation operations are thread-safe

## Future Enhancements
- Support for multiple input files with concurrent processing
- Configurable time window sizes (5-min, 15-min, hourly)
- Date range and log level filtering
- CSV/HTML export formats
- Memory-efficient batching for extremely large files
