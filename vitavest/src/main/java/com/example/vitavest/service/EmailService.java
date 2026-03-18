package com.example.vitavest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendWelcomeMail(String toEmail, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Welcome to VitaVest 🌱");
        message.setText("Hi " + name + ",\n\n"
                + "Welcome to VitaVest! Your account has been successfully created.\n\n"
                + "Start your wellness journey today!\n\n"
                + "– The VitaVest Team");
        mailSender.send(message);
    }
}