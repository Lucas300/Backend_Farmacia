package com.farmacia.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class EmailTest {

    @Autowired
    private JavaMailSender mailSender;

    @PostConstruct
    public void testEmail() {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("ludaniel.sd@gmail.com");
            message.setSubject("Teste");
            message.setText("Email de teste");
            mailSender.send(message);
            System.out.println("Email enviado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
