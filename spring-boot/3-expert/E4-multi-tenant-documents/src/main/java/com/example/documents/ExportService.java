package com.example.documents;

import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ExportService {

    private final DocumentRepository documents;

    public ExportService(DocumentRepository documents) {
        this.documents = documents;
    }

    @Async
    public CompletableFuture<String> export() {
        return CompletableFuture.completedFuture(String.join("\n", documents.list()));
    }
}
