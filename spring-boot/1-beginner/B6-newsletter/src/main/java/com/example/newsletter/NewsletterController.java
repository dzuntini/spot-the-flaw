package com.example.newsletter;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/newsletter")
public class NewsletterController {

    private static final String ADMIN_TOKEN = "FAKE-admin-token";

    private final SubscriberStore subscribers;
    private final MailProvider mailProvider;

    public NewsletterController(SubscriberStore subscribers, MailProvider mailProvider) {
        this.subscribers = subscribers;
        this.mailProvider = mailProvider;
    }

    @PostMapping("/subscribers")
    @ResponseStatus(HttpStatus.CREATED)
    public void subscribe(@RequestParam String email) {
        subscribers.add(email);
    }

    @PostMapping("/campaigns")
    public ResponseEntity<Integer> send(@RequestHeader("X-Admin-Token") String token, @RequestParam String subject) {
        if (!ADMIN_TOKEN.equals(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<String> recipients = subscribers.all();
        recipients.forEach(email -> mailProvider.send(email, subject));
        return ResponseEntity.ok(recipients.size());
    }
}
