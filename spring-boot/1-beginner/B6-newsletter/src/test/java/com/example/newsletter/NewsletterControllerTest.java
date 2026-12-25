package com.example.newsletter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class NewsletterControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void sendsACampaign() throws Exception {
        mvc.perform(post("/newsletter/subscribers").param("email", "alice@example.com"))
                .andExpect(status().isCreated());

        mvc.perform(post("/newsletter/campaigns")
                        .header("X-Admin-Token", "FAKE-admin-token")
                        .param("subject", "Hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("1"));
    }

    @Test
    void rejectsAWrongToken() throws Exception {
        mvc.perform(post("/newsletter/campaigns").header("X-Admin-Token", "nope").param("subject", "Hello"))
                .andExpect(status().isForbidden());
    }
}
