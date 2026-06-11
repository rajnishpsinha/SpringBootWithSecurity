package com.example.webclient.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciServiceTest {

    private final FibonacciService service = new FibonacciService();

    @Test
    void getFibonacciUpTo50() {
        List<Integer> result = service.getFibonacciUpTo(50);
        assertEquals(List.of(0, 1, 1, 2, 3, 5, 8, 13, 21, 34), result);
    }

    @Test
    void allValuesWithinLimit() {
        List<Integer> result = service.getFibonacciUpTo(50);
        assertTrue(result.stream().allMatch(n -> n <= 50));
    }
}
