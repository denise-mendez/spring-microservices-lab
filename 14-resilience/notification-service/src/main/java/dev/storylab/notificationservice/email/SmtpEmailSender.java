package dev.storylab.notificationservice.email;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Profile("smtp")
@Service
public class SmtpEmailSender implements EmailSender {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.from}")
    private String from;

    public SmtpEmailSender(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void send(EmailNotification notification) {
        SimpleMailMessage message = new SimpleMailMessage();


        message.setFrom(from);
        message.setTo(notification.recipient());
        message.setSubject(notification.subject());
        message.setText(notification.body());

        mailSender.send(message);
    }
}