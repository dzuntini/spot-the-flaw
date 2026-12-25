package com.example.parts;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OldPartSearch {

    public List<Part> search(List<Part> parts, String text) {
        List<Part> result = new ArrayList<>();
        for (Part part : parts) {
            if (part.label().startsWith(text) || part.reference().startsWith(text)) {
                result.add(part);
            }
        }
        return result;
    }
}
