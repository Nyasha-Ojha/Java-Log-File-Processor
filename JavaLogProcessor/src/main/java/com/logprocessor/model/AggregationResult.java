package com.logprocessor.model;

import java.util.List;
import java.util.Map;

public record AggregationResult(
    Map<String, Long> logLevelCounts,
    List<TimeWindowData> errorTimeWindows,
    List<ErrorMessageCount> topErrorMessages,
    long totalLines,
    long malformedLines,
    long executionTimeMs
) {
}
