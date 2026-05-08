package com.tjtest.backend.application.mail;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.tjtest.backend.domain.Solicitation;

@Service
public class SolicitationMailService {

    private final JavaMailSender mailSender;

    public SolicitationMailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendStatusUpdate(Solicitation solicitation) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(solicitation.getApplicant());
        message.setSubject("Solicitation update: " + solicitation.getTitle());
        message.setText("Your solicitation \"" + solicitation.getTitle() + "\" status changed to: " + solicitation.getStatus());
        message.setFrom("noreply@tjtest.com");

        mailSender.send(message);
    }
}
