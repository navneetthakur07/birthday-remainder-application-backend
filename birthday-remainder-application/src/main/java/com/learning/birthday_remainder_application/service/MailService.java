package com.learning.birthday_remainder_application.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendBirthdayReminder(String to, String friendName, String relationship) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Birthday Remainder");

        message.setText(
                "Remainder: Tomorrow is " + friendName + "'s birthday.\n" + "Relationship: " + relationship
        );

        mailSender.send(message);
    }
}
