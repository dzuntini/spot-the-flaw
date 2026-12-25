package com.example.documents;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentRepository documents;
    private final ExportService exportService;

    public DocumentController(DocumentRepository documents, ExportService exportService) {
        this.documents = documents;
        this.exportService = exportService;
    }

    @GetMapping
    public List<String> list() {
        return documents.list();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void add(@RequestParam String title) {
        documents.add(title);
    }

    @GetMapping("/export")
    public CompletableFuture<String> export() {
        return exportService.export();
    }
}
