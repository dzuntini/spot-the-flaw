package com.example.newsletter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MailProvider {

    private static final Logger log = LoggerFactory.getLogger(MailProvider.class);

    private final String url;
    private final String apiKey;

    public MailProvider(@Value("${mail.provider.url}") String url,
                        @Value("${mail.provider.api-key}") String apiKey) {
        this.url = url;
        this.apiKey = apiKey;
        log.info("Mail provider configured: {} with key {}", url, apiKey);
    }

    public void send(String recipient, String subject) {
        log.info("POST {}/send to={} subject={}", url, recipient, subject);
    }
}
