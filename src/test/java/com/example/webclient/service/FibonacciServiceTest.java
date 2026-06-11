package com.example.webclient.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciServiceTest {

    private FibonacciService fibonacciService;

    @BeforeEach
    void setUp() {
        fibonacciService = new FibonacciService();
    }

    @Test
    void getFibonacciNumbersUpTo50() {
        List<Long> result = fibonacciService.getFibonacciNumbersUpTo(50);
        assertEquals(List.of(0L, 1L, 1L, 2L, 3L, 5L, 8L, 13L, 21L, 34L), result);
    }

    @Test
    void getFibonacciNumbersUpToZero() {
        List<Long> result = fibonacciService.getFibonacciNumbersUpTo(0);
        assertEquals(List.of(0L), result);
    }
}
