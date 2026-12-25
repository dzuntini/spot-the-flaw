package com.example.portal;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InvoiceService {

    private static final Logger log = LoggerFactory.getLogger(InvoiceService.class);

    private final InvoiceRepository repository;

    public InvoiceService(InvoiceRepository repository) {
        this.repository = repository;
    }

    public List<InvoiceView> list(String user) {
        return repository.findByOwner(user).stream().map(InvoiceView::of).toList();
    }

    public Optional<InvoiceView> find(Long id, String user) {
        log.info("{} views invoice {}", user, id);
        return repository.findById(id).map(InvoiceView::of);
    }

    public void dispute(Long id, String user) {
        log.info("{} disputes invoice {}", user, id);
        repository.findById(id).orElseThrow().dispute();
    }
}
