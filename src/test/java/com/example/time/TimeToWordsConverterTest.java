package com.example.time;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TimeToWordsConverterTest {

    private final TimeToWordsConverter converter = new TimeToWordsConverter();

    @Test
    void testMidnight() {
        assertEquals("midnight", converter.convert(0, 0));
    }

    @Test
    void testNoon() {
        assertEquals("noon", converter.convert(12, 0));
    }

    @Test
    void testOClock() {
        assertEquals("one o'clock", converter.convert(1, 0));
    }

    @Test
    void testQuarterPast() {
        assertEquals("quarter past four", converter.convert(4, 15));
    }

    @Test
    void testHalfPast() {
        assertEquals("half past seven", converter.convert(7, 30));
    }

    @Test
    void testQuarterTo() {
        assertEquals("quarter to ten", converter.convert(9, 45));
    }

    @Test
    void testTwentyFivePast() {
        assertEquals("twenty-five past six", converter.convert(6, 25));
    }

    @Test
    void testTwentyToNine() {
        assertEquals("twenty to nine", converter.convert(8, 40));
    }

    @Test
    void throwsOnInvalidHour() {
        assertThrows(IllegalArgumentException.class, () -> converter.convert(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> converter.convert(24, 0));
    }

    @Test
    void throwsOnInvalidMinute() {
        assertThrows(IllegalArgumentException.class, () -> converter.convert(12, -1));
        assertThrows(IllegalArgumentException.class, () -> converter.convert(12, 60));
    }
}
