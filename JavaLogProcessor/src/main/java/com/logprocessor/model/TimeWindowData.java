package com.logprocessor.model;

import java.time.LocalDateTime;

public record TimeWindowData(
    LocalDateTime windowStart,
    int errorCount
) implements Comparable<TimeWindowData> {
    @Override
    public int compareTo(TimeWindowData other) {
        return this.windowStart.compareTo(other.windowStart);
    }
}
