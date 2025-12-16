package com.logprocessor.model;

public record ErrorMessageCount(
    String message,
    long count
) implements Comparable<ErrorMessageCount> {
    @Override
    public int compareTo(ErrorMessageCount other) {
        int countCompare = Long.compare(other.count, this.count);
        if (countCompare != 0) {
            return countCompare;
        }
        return this.message.compareTo(other.message);
    }
}
