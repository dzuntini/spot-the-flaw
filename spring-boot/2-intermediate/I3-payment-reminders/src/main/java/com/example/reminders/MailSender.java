package com.example.reminders;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class MailSender {

    private static final Logger log = LoggerFactory.getLogger(MailSender.class);

    public void send(String recipient, String message) {
        log.info("Email to {}: {}", recipient, message);
    }
}
