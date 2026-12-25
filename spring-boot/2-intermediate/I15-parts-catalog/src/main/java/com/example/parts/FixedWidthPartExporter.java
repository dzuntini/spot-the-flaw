package com.example.parts;

import java.util.List;
import org.springframework.stereotype.Component;

@Component("fixed")
public class FixedWidthPartExporter implements PartExporter {

    @Override
    public String export(List<Part> parts) {
        StringBuilder text = new StringBuilder();
        parts.forEach(part -> text.append(String.format("%-10s%-30s%10s%n",
                part.reference(), part.label(), part.price())));
        return text.toString();
    }
}
