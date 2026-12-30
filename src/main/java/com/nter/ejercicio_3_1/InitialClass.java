package com.nter.ejercicio_3_1;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class InitialClass {

    @PostConstruct
    public void init(){
        System.out.println("Hola desde la clase inicial");
    }
}
