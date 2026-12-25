package com.example.debits;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class DebitsApplication {

    public static void main(String[] args) {
        SpringApplication.run(DebitsApplication.class, args);
    }
}
