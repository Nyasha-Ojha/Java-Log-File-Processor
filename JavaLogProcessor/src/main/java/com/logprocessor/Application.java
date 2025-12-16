package com.logprocessor;

import com.logprocessor.aggregator.LogProcessor;
import com.logprocessor.cli.ArgumentParser;
import com.logprocessor.model.AggregationResult;
import com.logprocessor.util.OutputFormatter;

import java.io.IOException;
import java.nio.file.Path;

public class Application {
    
    public static void main(String[] args) {
        try {
            ArgumentParser argParser = ArgumentParser.parse(args);
            Path logFilePath = argParser.getLogFilePath();
            
            System.out.println("Starting log processing...");
            System.out.println("Input file: " + logFilePath.toAbsolutePath());
            
            LogProcessor processor = new LogProcessor();
            AggregationResult result = processor.process(logFilePath);
            
            OutputFormatter.printConsoleSummary(result);
            OutputFormatter.printJsonOutput(result);
            
        } catch (IOException e) {
            System.err.println("Error: Failed to read log file - " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error: An unexpected error occurred - " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
