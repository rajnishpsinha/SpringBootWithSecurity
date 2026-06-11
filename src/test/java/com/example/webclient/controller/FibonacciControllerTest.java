package com.example.webclient.controller;

import com.example.webclient.service.FibonacciService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciControllerTest {

    private FibonacciController fibonacciController;

    @BeforeEach
    void setUp() {
        fibonacciController = new FibonacciController(new FibonacciService());
    }

    @Test
    void fibonacci() {
        List<Long> result = fibonacciController.fibonacci();
        assertEquals(List.of(0L, 1L, 1L, 2L, 3L, 5L, 8L, 13L, 21L, 34L), result);
        assertTrue(result.stream().allMatch(n -> n <= 50));
    }
}
