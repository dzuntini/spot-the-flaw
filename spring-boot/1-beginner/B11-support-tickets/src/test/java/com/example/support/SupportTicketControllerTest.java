package com.example.support;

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
class SupportTicketControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void opensATicket() throws Exception {
        mvc.perform(post("/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"customerEmail": "alice@example.com", "subject": "Invoice", "message": "Please help"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.subject").value("Invoice"))
                .andExpect(jsonPath("$.internalStatus").value("NEW"));
    }
}
