// SbEmployeeAppApplication.java
package com.pawan;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SbEmployeeAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(SbEmployeeAppApplication.class, args);
    }
    
    @Bean
    public ModelMapper getMapper() {
        return new ModelMapper();
    }
}