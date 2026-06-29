package com.example.ms_resumen_vital.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Nombre de la cola específica para este servicio
    public static final String COLA_RESUMENES = "resumenes.vitales.queue";
    // Nombre del Exchange (DEBE ser el mismo que en los otros microservicios)
    public static final String EXCHANGE_HOSPITAL = "hospital.exchange";

    // 1. Declaramos la cola
    @Bean
    public Queue colaResumenes() {
        return new Queue(COLA_RESUMENES, true);
    }

    // 2. Declaramos el Exchange (RabbitMQ lo crea si no existe)
    @Bean
    public TopicExchange hospitalExchange() {
        return new TopicExchange(EXCHANGE_HOSPITAL);
    }

    // 3. EL BINDING (El "reglamento de tránsito")
    // Conecta la cola al exchange usando la clave "resumen.vital"
    @Bean
    public Binding bindingResumenes(Queue colaResumenes, TopicExchange hospitalExchange) {
        return BindingBuilder.bind(colaResumenes)
                             .to(hospitalExchange)
                             .with("resumen.vital"); // Aquí está la magia
    }

    // 4. Conversor para que puedas enviar Objetos/Maps y se conviertan a JSON
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}