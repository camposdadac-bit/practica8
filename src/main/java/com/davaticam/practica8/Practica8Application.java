package com.davaticam.practica8;

import com.davaticam.practica8.test.TestConsultas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Practica8Application {

    public static void main(String[] args) {
        SpringApplication.run(Practica8Application.class, args);
    }

    @Bean
    public CommandLineRunner run (TestConsultas testConsultas){
        return args -> testConsultas.ejecutar();
    }
}
