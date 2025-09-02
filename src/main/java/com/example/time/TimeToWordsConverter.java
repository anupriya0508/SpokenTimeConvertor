package com.example.time;

/**
 * Converts digital time (HH:mm) to British English spoken form.
 * Thread-safe and stateless.
 */
public final class TimeToWordsConverter {
    /**
     * Converts a given hour and minute to its spoken British English form.
     * @param hour the hour (0-23)
     * @param minute the minute (0-59)
     * @return the spoken form
     * @throws IllegalArgumentException if hour or minute are out of range
     */
    public String convert(final int hour, final int minute) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be between 0 and 23.");
        }
        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Minute must be between 0 and 59.");
        }
        if (hour == 0 && minute == 0) {
            return "midnight";
        }
        if (hour == 12 && minute == 0) {
            return "noon";
        }
        final String hourWord = NumberToWordsMapper.toWords((hour % 12 == 0) ? 12 : hour % 12);
        final String nextHourWord = NumberToWordsMapper.toWords(((hour + 1) % 12 == 0) ? 12 : (hour + 1) % 12);
        if (minute == 0) {
            return hourWord + " o'clock";
        } else if (minute == 15) {
            return "quarter past " + hourWord;
        } else if (minute == 30) {
            return "half past " + hourWord;
        } else if (minute == 45) {
            return "quarter to " + nextHourWord;
        } else if (minute < 30) {
            return NumberToWordsMapper.toWords(minute) + " past " + hourWord;
        } else {
            return NumberToWordsMapper.toWords(60 - minute) + " to " + nextHourWord;
        }
    }
}
