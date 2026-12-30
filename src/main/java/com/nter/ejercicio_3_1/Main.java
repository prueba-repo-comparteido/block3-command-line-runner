package com.nter.ejercicio_3_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

        /*
            Se ejecuta en ese orden porque @PostConstruct se ejecuta durante la
            creación de cada Bean y CommandLineRunner después del arranque
         */
    }
}