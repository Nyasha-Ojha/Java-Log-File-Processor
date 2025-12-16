package com.logprocessor.parser;

import com.logprocessor.model.LogEntry;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {
    
    private static final Pattern LOG_PATTERN = Pattern.compile(
        "^\\[([^\\]]+)\\]\\s+\\[([^\\]]+)\\]\\s+\\[([^\\]]+)\\]\\s+(.+)$"
    );
    
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = 
        DateTimeFormatter.ISO_DATE_TIME;
    
    public Optional<LogEntry> parseLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return Optional.empty();
        }
        
        try {
            Matcher matcher = LOG_PATTERN.matcher(line);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            
            String timestampStr = matcher.group(1);
            String logLevel = matcher.group(2);
            String threadId = matcher.group(3);
            String message = matcher.group(4);
            
            LocalDateTime timestamp = LocalDateTime.parse(timestampStr, TIMESTAMP_FORMATTER);
            
            return Optional.of(new LogEntry(timestamp, logLevel, threadId, message));
            
        } catch (DateTimeParseException | IllegalStateException e) {
            return Optional.empty();
        }
    }
}
