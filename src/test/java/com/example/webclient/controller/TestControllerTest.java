package com.example.webclient.controller;

import com.example.webclient.service.GreetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestControllerTest {

    private TestController testController;

    @BeforeEach
    void setUp() {
        GreetService greetService=new GreetService();
        String applicationName="Test Application";
        testController = new TestController(greetService);
    }

    @Test
    void greet() {
       String result= testController.greet();
       assertEquals("Hello World!", result);
    }
}