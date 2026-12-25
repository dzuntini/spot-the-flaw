package com.example.onboarding;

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
class OnboardingControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void createsACustomer() throws Exception {
        mvc.perform(post("/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "identity": {"firstName": "Alice", "lastName": "Martin",
                                               "birthDate": "1990-05-04", "nationality": "FR"},
                                  "address": {"street": "1 Main Street", "zipCode": "75001",
                                              "city": "Paris", "country": "France"},
                                  "contact": {"email": "alice@example.com", "phone": "0102030405"},
                                  "company": {"name": "ACME", "vatNumber": "FR123", "employees": 12},
                                  "options": {"newsletter": true, "language": "fr"}
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customer.displayName").value("Alice MARTIN"))
                .andExpect(jsonPath("$.customer.segment").value("SMALL"));
    }
}
