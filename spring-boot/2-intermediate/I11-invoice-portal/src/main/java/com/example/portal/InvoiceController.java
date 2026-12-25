package com.example.portal;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @GetMapping
    public List<InvoiceView> list(@RequestHeader("X-User") String user) {
        return service.list(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceView> find(@RequestHeader("X-User") String user, @PathVariable Long id) {
        return ResponseEntity.of(service.find(id, user));
    }

    @PostMapping("/{id}/dispute")
    public void dispute(@RequestHeader("X-User") String user, @PathVariable Long id) {
        service.dispute(id, user);
    }
}
