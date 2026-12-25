package com.example.parts;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parts")
public class PartController {

    private final PartService service;
    private final Map<String, PartExporter> exporters;

    public PartController(PartService service, Map<String, PartExporter> exporters) {
        this.service = service;
        this.exporters = exporters;
    }

    @GetMapping
    public List<Part> search(@RequestParam(defaultValue = "") String text) {
        return service.search(text);
    }

    @GetMapping("/export")
    public ResponseEntity<String> export(@RequestParam(defaultValue = "csv") String format) {
        PartExporter exporter = exporters.get(format);
        return exporter == null
                ? ResponseEntity.badRequest().build()
                : ResponseEntity.ok(exporter.export(service.search("")));
    }
}
