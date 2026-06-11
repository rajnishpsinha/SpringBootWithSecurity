package com.example.webclient.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FibonacciService {

    public List<Long> getFibonacciNumbersUpTo(long limit) {
        List<Long> result = new ArrayList<>();
        long a = 0, b = 1;
        while (a <= limit) {
            result.add(a);
            long next = a + b;
            a = b;
            b = next;
        }
        return result;
    }
}
