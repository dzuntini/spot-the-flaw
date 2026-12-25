package com.example.search;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ProductSearchTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void findsVisibleProductsOnly() throws Exception {
        mvc.perform(get("/products").param("text", "lamp"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void sortsByPrice() throws Exception {
        mvc.perform(get("/products").param("text", "lamp").param("sort", "price DESC"))
                .andExpect(jsonPath("$[0].name").value("Floor lamp"));
    }
}
