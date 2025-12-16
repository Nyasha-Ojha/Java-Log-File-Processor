package com.logprocessor.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.logprocessor.model.AggregationResult;
import com.logprocessor.model.ErrorMessageCount;
import com.logprocessor.model.TimeWindowData;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputFormatter {
    
    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .create();
    
    public static void printConsoleSummary(AggregationResult result) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("LOG PROCESSING SUMMARY");
        System.out.println("=".repeat(80));
        
        System.out.println("\nLog Level Counts:");
        System.out.println("-".repeat(40));
        System.out.printf("%-15s | %10s%n", "Log Level", "Count");
        System.out.println("-".repeat(40));
        
        result.logLevelCounts().forEach((level, count) -> {
            System.out.printf("%-15s | %,10d%n", level, count);
        });
        
        System.out.println("\nProcessing Statistics:");
        System.out.println("-".repeat(40));
        System.out.printf("Total Lines Processed: %,d%n", result.totalLines());
        System.out.printf("Malformed Lines: %,d%n", result.malformedLines());
        System.out.printf("Execution Time: %,d ms%n", result.executionTimeMs());
        System.out.println("=".repeat(80) + "\n");
    }
    
    public static void printJsonOutput(AggregationResult result) {
        Map<String, Object> jsonOutput = new HashMap<>();
        
        jsonOutput.put("logLevelCounts", result.logLevelCounts());
        
        List<Map<String, Object>> timeWindows = result.errorTimeWindows().stream()
            .map(tw -> {
                Map<String, Object> window = new HashMap<>();
                window.put("windowStart", tw.windowStart().toString());
                window.put("errorCount", tw.errorCount());
                return window;
            })
            .collect(Collectors.toList());
        jsonOutput.put("errorTimeWindows", timeWindows);
        
        List<Map<String, Object>> topErrors = result.topErrorMessages().stream()
            .map(em -> {
                Map<String, Object> error = new HashMap<>();
                error.put("message", em.message());
                error.put("count", em.count());
                return error;
            })
            .collect(Collectors.toList());
        jsonOutput.put("topErrorMessages", topErrors);
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("totalLines", result.totalLines());
        metadata.put("malformedLines", result.malformedLines());
        metadata.put("executionTimeMs", result.executionTimeMs());
        jsonOutput.put("metadata", metadata);
        
        System.out.println("JSON OUTPUT:");
        System.out.println(GSON.toJson(jsonOutput));
    }
}
