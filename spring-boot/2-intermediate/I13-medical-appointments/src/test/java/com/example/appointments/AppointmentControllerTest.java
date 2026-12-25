package com.example.appointments;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AppointmentControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void booksAnAppointment() throws Exception {
        mvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"patient": "Alice Martin", "socialSecurityNumber": "FAKE-SSN-001",
                                 "email": "alice@example.com", "doctor": "Dr House", "day": "2027-02-01",
                                 "reason": "Chest pain"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().string("Dr House@2027-02-01"));
    }
}
