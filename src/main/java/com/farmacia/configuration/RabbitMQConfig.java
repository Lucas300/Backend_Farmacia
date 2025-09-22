package com.farmacia.configuration;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String PRODUTO_QUEUE = "produtoQueue";

    @Bean
    public Queue queue() {
        return new Queue(PRODUTO_QUEUE, true);
    }
}
