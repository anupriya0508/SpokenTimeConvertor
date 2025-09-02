package com.example.time.util;

/**
 * Utility class for parsing and validating time input in HH:mm format.
 * This class is not instantiable.
 */
public final class TimeInputParser {
    private TimeInputParser() {
        throw new AssertionError("Cannot instantiate utility class");
    }

    /**
     * Parses a time string in HH:mm format.
     * @param input the time string
     * @return an array with hour and minute
     * @throws IllegalArgumentException if input is invalid
     */
    public static int[] parse(final String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null.");
        }
        if (!input.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("Invalid time format. Please use HH:mm (e.g., 07:30)." );
        }
        String[] parts = input.split(":");
        int hour;
        int minute;
        try {
            hour = Integer.parseInt(parts[0]);
            minute = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Time must be numeric.", e);
        }
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be between 0 and 23.");
        }
        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Minute must be between 0 and 59.");
        }
        return new int[] { hour, minute };
    }
}

