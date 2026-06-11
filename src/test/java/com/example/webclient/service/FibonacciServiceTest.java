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
    void getFibonacciUpTo50() {
        List<Integer> result = fibonacciService.getFibonacciUpTo(50);
        assertEquals(List.of(0, 1, 1, 2, 3, 5, 8, 13, 21, 34), result);
    }

    @Test
    void getFibonacciUpToZero() {
        List<Integer> result = fibonacciService.getFibonacciUpTo(0);
        assertEquals(List.of(0), result);
    }
}
