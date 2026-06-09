package com.example.webclient.controller;


import com.example.webclient.service.GreetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test/r1")
public class TestController {

    private final GreetService greetService;

    @Value("${COMPANY_NAME: IT Company}")
    private  String comapnyName;

    @Autowired
    public TestController(GreetService greetService) {
        this.greetService = greetService;
    }



@GetMapping("/greet")
 public String greet(){
    String result= greetService.sayHello();
    return result;
}

    @GetMapping("/show")
    public String show(){

        return comapnyName;
    }
}
