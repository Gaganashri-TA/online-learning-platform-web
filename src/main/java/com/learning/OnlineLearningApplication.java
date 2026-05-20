package com.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OnlineLearningApplication {
    public static void main(String[] args) {
        SpringApplication.run(OnlineLearningApplication.class, args);
        System.out.println("========================================");
        System.out.println("Online Learning Platform Started!");
        System.out.println("Access at: http://localhost:8080");
        System.out.println("========================================");
    }
}