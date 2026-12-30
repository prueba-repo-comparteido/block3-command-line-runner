package com.nter.ejercicio_3_1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ThirdClass implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Soy la tercera clase");

        if (args.length == 0){
            System.err.println("No se pasaron parametros");
        }else{
            for (String s : args){
                System.out.println(s);
            }
        }
    }
}
