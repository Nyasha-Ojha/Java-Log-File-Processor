package com.logprocessor.model;

import java.time.LocalDateTime;

public record LogEntry(
    LocalDateTime timestamp,
    String logLevel,
    String threadId,
    String message
) {
    public boolean isError() {
        return "ERROR".equalsIgnoreCase(logLevel);
    }
}
