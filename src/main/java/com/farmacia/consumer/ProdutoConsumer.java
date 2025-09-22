package com.farmacia.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.farmacia.configuration.RabbitMQConfig;

@Component
public class ProdutoConsumer {

    @Autowired
    private JavaMailSender mailSender;

    @RabbitListener(queues = RabbitMQConfig.PRODUTO_QUEUE)
    public void processMessage(String message) {
        SimpleMailMessage email = new SimpleMailMessage();
        email.setTo("ludaniel.sd@gmail.com"); 
        email.setSubject("Notificação Farmácia");
        email.setText(message);
        mailSender.send(email);
    }
}
