package com.example.time;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberToWordsMapperTest {
    @Test
    void mapsBasicNumbers() {
        assertEquals("zero", NumberToWordsMapper.toWords(0));
        assertEquals("one", NumberToWordsMapper.toWords(1));
        assertEquals("ten", NumberToWordsMapper.toWords(10));
        assertEquals("twenty", NumberToWordsMapper.toWords(20));
        assertEquals("fifty", NumberToWordsMapper.toWords(50));
    }

    @Test
    void mapsCompoundNumbers() {
        assertEquals("twenty-one", NumberToWordsMapper.toWords(21));
        assertEquals("thirty-five", NumberToWordsMapper.toWords(35));
        assertEquals("forty-nine", NumberToWordsMapper.toWords(49));
        assertEquals("fifty-nine", NumberToWordsMapper.toWords(59));
    }

    @Test
    void throwsOnOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> NumberToWordsMapper.toWords(-1));
        assertThrows(IllegalArgumentException.class, () -> NumberToWordsMapper.toWords(60));
        assertThrows(IllegalArgumentException.class, () -> NumberToWordsMapper.toWords(100));
    }
}

