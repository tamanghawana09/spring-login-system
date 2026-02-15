package com.hawana.springloginsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringLoginSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringLoginSystemApplication.class, args);
        System.out.println("!!! The system has started !!!");
    }

}
