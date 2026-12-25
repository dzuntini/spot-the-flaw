package com.example.customer;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest
class TierControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void returnsTheTier() throws Exception {
        mvc.perform(get("/customers/alice/tier")).andExpect(content().string("GOLD"));
        mvc.perform(get("/customers/bob/tier")).andExpect(content().string("STANDARD"));
    }
}
