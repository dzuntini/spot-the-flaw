package com.example.parts;

import java.util.List;
import org.springframework.stereotype.Component;

@Component("csv")
public class CsvPartExporter implements PartExporter {

    @Override
    public String export(List<Part> parts) {
        StringBuilder csv = new StringBuilder("reference;label;price\n");
        parts.forEach(part -> csv.append(part.reference()).append(';')
                .append(part.label()).append(';').append(part.price()).append('\n'));
        return csv.toString();
    }
}
