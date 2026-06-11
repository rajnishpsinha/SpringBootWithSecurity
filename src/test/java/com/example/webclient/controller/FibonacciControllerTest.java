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
        List<Integer> result = fibonacciController.fibonacci();
        assertEquals(List.of(0, 1, 1, 2, 3, 5, 8, 13, 21, 34), result);
    }
}
