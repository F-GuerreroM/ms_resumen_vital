package com.example.ms_resumen_vital.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class ResumenService {

    private final RabbitTemplate rabbitTemplate;

    public ResumenService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // 300000 milisegundos = 5 minutos
    // 10000 milisegundos = 10 segundos
    @Scheduled(fixedRate = 10000) 
    public void enviarResumenP0eriodico() {
        System.out.println("🕒 Generando resumen de señales vitales...");

        // Simulamos un resumen (aquí iría tu lógica de negocio)
        Map<String, Object> resumen = new HashMap<>();
        resumen.put("reporte", "Resumen de señales vitales de los últimos 5 minutos");
        resumen.put("pacientesMonitoreados", 10);
        resumen.put("estado", "Normal");

        // Enviamos a una cola diferente para separar responsabilidades
        rabbitTemplate.convertAndSend("hospital.exchange", "resumen.vital", resumen);
        
        System.out.println("✅ Resumen enviado a la cola de resúmenes.");
    }
}