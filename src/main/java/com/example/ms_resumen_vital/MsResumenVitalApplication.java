package com.example.ms_resumen_vital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // <-- Clave para el productor periódico
public class MsResumenVitalApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsResumenVitalApplication.class, args);
    }
}