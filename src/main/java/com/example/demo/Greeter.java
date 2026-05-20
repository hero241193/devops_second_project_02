package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class Greeter {

    public String greet(String someone) {
        return String.format("Hello, %s!", someone);
    }
}
