package com.example.rooms;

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
class ReservationControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void booksARoom() throws Exception {
        mvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"room": "Turing", "day": "2027-03-01", "organizer": "Alice"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.room").value("Turing"));
    }

    @Test
    void roomIsRequired() throws Exception {
        mvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"room": "", "day": "2027-03-01", "organizer": "Alice"}
                                """))
                .andExpect(jsonPath("$.message").value("Error: Room is required"));
    }
}
