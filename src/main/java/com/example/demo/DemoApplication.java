package com.example.demo;

import com.example.demo.model.HelloWorld;
import com.example.demo.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private BusinessService bs;

    public DemoApplication(BusinessService bs) {
        this.bs = bs;
    }
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        HelloWorld helloMessage = bs.gethelloWorld();
        System.out.println(helloMessage);
    }
}
