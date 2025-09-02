package com.example.time;

import com.example.time.util.TimeInputParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TimeInputParserTest {
    @Test
    void parsesValidTime() {
        assertArrayEquals(new int[]{7, 30}, TimeInputParser.parse("07:30"));
        assertArrayEquals(new int[]{0, 0}, TimeInputParser.parse("00:00"));
        assertArrayEquals(new int[]{23, 59}, TimeInputParser.parse("23:59"));
    }

    @Test
    void throwsOnNullInput() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse(null));
        assertTrue(e.getMessage().contains("null"));
    }

    @Test
    void throwsOnInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse("7:30"));
        assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse("0730"));
        assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse("24:00"));
        assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse("12:60"));
        assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse("-01:00"));
        assertThrows(IllegalArgumentException.class, () -> TimeInputParser.parse("ab:cd"));
    }
}
