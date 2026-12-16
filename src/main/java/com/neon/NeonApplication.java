package com.neon;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

//@EnableScheduling
@SpringBootApplication
public class NeonApplication {
    public static void main(String[] args) {

        SpringApplication.run(NeonApplication.class, args);
    }
}
