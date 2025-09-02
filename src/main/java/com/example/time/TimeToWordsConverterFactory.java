package com.example.time;

/**
 * Factory for creating TimeToWordsConverter instances.
 * Allows for future extensibility (e.g., different locales).
 */
public final class TimeToWordsConverterFactory {
    private TimeToWordsConverterFactory() {
        throw new AssertionError("Cannot instantiate factory class");
    }

    public static TimeToWordsConverter create() {
        return new TimeToWordsConverter();
    }
}

