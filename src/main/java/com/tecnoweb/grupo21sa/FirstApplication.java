package com.tecnoweb.grupo21sa;

import com.tecnoweb.grupo21sa.connection.ConnectionCore;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstApplication {
    public static void main(String[] args) {
        SpringApplication.run(FirstApplication.class, args);
        ConnectionCore.start();
    }
}
