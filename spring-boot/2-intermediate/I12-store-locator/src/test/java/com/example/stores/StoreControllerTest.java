package com.example.stores;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest
class StoreControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void returnsAStore() throws Exception {
        mvc.perform(get("/api/stores/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.label").value("Paris Opera"))
                .andExpect(jsonPath("$.contact.phone").value("+33100000001"))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }
}
