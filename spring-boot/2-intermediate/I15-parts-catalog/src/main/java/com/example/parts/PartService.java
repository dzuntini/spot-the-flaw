package com.example.parts;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PartService {

    private static final List<Part> PARTS = List.of(
            new Part("BR-100", "Brake pad", new BigDecimal("24.90")),
            new Part("BR-200", "Brake disc", new BigDecimal("59.00")),
            new Part("FL-300", "Oil filter", new BigDecimal("8.50")));

    private final OldPartSearch oldPartSearch;
    private final boolean oldSearchEnabled;

    public PartService(OldPartSearch oldPartSearch, @Value("${parts.old-search.enabled}") boolean oldSearchEnabled) {
        this.oldPartSearch = oldPartSearch;
        this.oldSearchEnabled = oldSearchEnabled;
    }

    public List<Part> search(String text) {
        if (oldSearchEnabled) {
            return oldPartSearch.search(PARTS, text);
        }
        // List<Part> result = new ArrayList<>();
        // for (Part part : PARTS) {
        //     if (part.label().indexOf(text) != -1) {
        //         result.add(part);
        //     }
        // }
        // return result;
        return PARTS.stream()
                .filter(part -> part.label().toLowerCase().contains(text.toLowerCase()))
                .toList();
    }
}
