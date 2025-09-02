package com.example.time;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for mapping numbers to their English word representations.
 * This class is not instantiable.
 */
public final class NumberToWordsMapper {
    private static final Map<Integer, String> NUMBER_WORDS;
    static {
        Map<Integer, String> map = new HashMap<>();
        map.put(0, "zero");
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        map.put(4, "four");
        map.put(5, "five");
        map.put(6, "six");
        map.put(7, "seven");
        map.put(8, "eight");
        map.put(9, "nine");
        map.put(10, "ten");
        map.put(11, "eleven");
        map.put(12, "twelve");
        map.put(13, "thirteen");
        map.put(14, "fourteen");
        map.put(15, "fifteen");
        map.put(16, "sixteen");
        map.put(17, "seventeen");
        map.put(18, "eighteen");
        map.put(19, "nineteen");
        map.put(20, "twenty");
        map.put(30, "thirty");
        map.put(40, "forty");
        map.put(50, "fifty");
        NUMBER_WORDS = Collections.unmodifiableMap(map);
    }

    private NumberToWordsMapper() {
        throw new AssertionError("Cannot instantiate utility class");
    }

    /**
     * Converts a number to its English word representation.
     * @param number the number to convert (0-59)
     * @return the word representation
     * @throws IllegalArgumentException if number is out of range
     */
    public static String toWords(final int number) {
        if (number < 0 || number > 59) {
            throw new IllegalArgumentException("Number must be between 0 and 59.");
        }
        if (number <= 20 || number % 10 == 0) {
            return NUMBER_WORDS.get(number);
        }
        return NUMBER_WORDS.get(number - number % 10) + "-" + NUMBER_WORDS.get(number % 10);
    }
}
