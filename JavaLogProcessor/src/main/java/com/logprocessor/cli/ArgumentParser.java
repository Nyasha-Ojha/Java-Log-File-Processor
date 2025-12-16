package com.logprocessor.cli;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ArgumentParser {
    
    private final Path logFilePath;
    
    private ArgumentParser(Path logFilePath) {
        this.logFilePath = logFilePath;
    }
    
    public static ArgumentParser parse(String[] args) {
        if (args == null || args.length < 1) {
            System.err.println("Error: Missing required argument.");
            System.err.println("Usage: java -jar log-processor.jar <log-file-path>");
            System.exit(1);
        }
        
        String filePath = args[0];
        Path path;
        
        try {
            path = Paths.get(filePath);
        } catch (Exception e) {
            System.err.println("Error: Invalid file path format: " + filePath);
            System.exit(1);
            return null;
        }
        
        if (!Files.exists(path)) {
            System.err.println("Error: Input file not found: " + filePath);
            System.exit(1);
        }
        
        if (!Files.isRegularFile(path)) {
            System.err.println("Error: Path is not a regular file: " + filePath);
            System.exit(1);
        }
        
        if (!Files.isReadable(path)) {
            System.err.println("Error: Input file is not readable: " + filePath);
            System.exit(1);
        }
        
        return new ArgumentParser(path);
    }
    
    public Path getLogFilePath() {
        return logFilePath;
    }
}
