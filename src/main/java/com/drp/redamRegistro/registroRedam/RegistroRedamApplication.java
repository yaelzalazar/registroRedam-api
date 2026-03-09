package com.drp.redamRegistro.registroRedam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
        scanBasePackages = "com.drp.redamRegistro.registroRedam"
)
public class RegistroRedamApplication {
    public static void main(String[] args) {
        SpringApplication.run(RegistroRedamApplication.class, args);
    }
}
