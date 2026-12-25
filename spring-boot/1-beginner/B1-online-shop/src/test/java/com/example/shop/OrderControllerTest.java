package com.example.shop;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private ProductRepository productRepository;

    @Test
    void orderWithDiscount() throws Exception {
        Product keyboard = productRepository.save(new Product("Keyboard", 50, 10));

        mvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\": " + keyboard.getId() + ", \"quantity\": 4}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.amount").value(216.0));
    }

    @Test
    void insufficientStock() throws Exception {
        Product mouse = productRepository.save(new Product("Mouse", 20, 1));

        mvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\": " + mouse.getId() + ", \"quantity\": 2}"))
                .andExpect(status().isConflict());
    }
}
