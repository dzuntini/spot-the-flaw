package com.example.pricing;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest
class PriceControllerTest {

    @Autowired
    private MockMvc mvc;
    @MockitoBean
    private CustomerClient customers;

    @Test
    void goldCustomersGetADiscount() throws Exception {
        when(customers.tier("alice")).thenReturn("GOLD");

        mvc.perform(get("/prices/KEYBOARD").param("customer", "alice"))
                .andExpect(status().isOk())
                .andExpect(content().string("45.0000"));
    }
}
