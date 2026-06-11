package com.example.webclient.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FibonacciService {

    public List<Integer> getFibonacciUpTo(int limit) {
        List<Integer> result = new ArrayList<>();
        int a = 0, b = 1;
        while (a <= limit) {
            result.add(a);
            int next = a + b;
            a = b;
            b = next;
        }
        return result;
    }
}
