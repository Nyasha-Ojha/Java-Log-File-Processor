package com.logprocessor.aggregator;

import com.logprocessor.model.ErrorMessageCount;
import com.logprocessor.model.LogEntry;
import com.logprocessor.model.TimeWindowData;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class LogAggregator {
    
    private final ConcurrentHashMap<String, AtomicLong> logLevelCounts = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<LocalDateTime, AtomicLong> errorTimeWindows = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, AtomicLong> errorMessageCounts = new ConcurrentHashMap<>();
    
    public void aggregate(LogEntry entry) {
        logLevelCounts
            .computeIfAbsent(entry.logLevel().toUpperCase(), k -> new AtomicLong(0))
            .incrementAndGet();
        
        if (entry.isError()) {
            LocalDateTime windowStart = entry.timestamp().truncatedTo(ChronoUnit.MINUTES);
            errorTimeWindows
                .computeIfAbsent(windowStart, k -> new AtomicLong(0))
                .incrementAndGet();
            
            errorMessageCounts
                .computeIfAbsent(entry.message(), k -> new AtomicLong(0))
                .incrementAndGet();
        }
    }
    
    public Map<String, Long> getLogLevelCounts() {
        return logLevelCounts.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().get(),
                (a, b) -> a,
                TreeMap::new
            ));
    }
    
    public List<TimeWindowData> getErrorTimeWindows() {
        return errorTimeWindows.entrySet().stream()
            .map(e -> new TimeWindowData(e.getKey(), e.getValue().intValue()))
            .sorted()
            .collect(Collectors.toList());
    }
    
    public List<ErrorMessageCount> getTopErrorMessages(int limit) {
        return errorMessageCounts.entrySet().stream()
            .map(e -> new ErrorMessageCount(e.getKey(), e.getValue().get()))
            .sorted()
            .limit(limit)
            .collect(Collectors.toList());
    }
}
