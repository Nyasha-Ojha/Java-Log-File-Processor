package com.logprocessor.aggregator;

import com.logprocessor.model.AggregationResult;
import com.logprocessor.model.LogEntry;
import com.logprocessor.parser.LogParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

public class LogProcessor {
    
    private final LogParser parser = new LogParser();
    
    public AggregationResult process(Path logFilePath) throws IOException {
        long startTime = System.nanoTime();
        
        LogAggregator aggregator = new LogAggregator();
        AtomicLong totalLines = new AtomicLong(0);
        AtomicLong malformedLines = new AtomicLong(0);
        
        try (Stream<String> lines = Files.lines(logFilePath)) {
            lines.parallel()
                .forEach(line -> {
                    totalLines.incrementAndGet();
                    Optional<LogEntry> entry = parser.parseLine(line);
                    
                    if (entry.isPresent()) {
                        aggregator.aggregate(entry.get());
                    } else {
                        malformedLines.incrementAndGet();
                    }
                });
        }
        
        long endTime = System.nanoTime();
        long executionTimeMs = (endTime - startTime) / 1_000_000;
        
        return new AggregationResult(
            aggregator.getLogLevelCounts(),
            aggregator.getErrorTimeWindows(),
            aggregator.getTopErrorMessages(10),
            totalLines.get(),
            malformedLines.get(),
            executionTimeMs
        );
    }
}
