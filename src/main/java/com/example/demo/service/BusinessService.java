package com.example.demo.service;

import com.example.demo.model.HelloWorld;
import org.springframework.stereotype.Component;

@Component
public class BusinessService {

    public HelloWorld gethelloWorld() {
        return new HelloWorld();
    }
}
