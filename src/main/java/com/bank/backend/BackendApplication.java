package com.bank.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendApplication .class, args);
        System.out.println("Registration Application Started!");
        System.out.println("Backend URL: http://localhost:8080");
        System.out.println("Register endpoint: POST http://localhost:8080/api/users/register");
    }
}