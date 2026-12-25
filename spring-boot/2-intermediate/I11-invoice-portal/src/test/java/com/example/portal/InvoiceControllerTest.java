package com.example.portal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class InvoiceControllerTest {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private InvoiceRepository repository;

    @Test
    void customersSeeTheirInvoices() throws Exception {
        Long id = repository.save(new Invoice("alice", new BigDecimal("120.00"))).getId();
        repository.save(new Invoice("bob", new BigDecimal("80.00")));

        mvc.perform(get("/invoices").header("X-User", "alice"))
                .andExpect(jsonPath("$.length()").value(1));
        mvc.perform(get("/invoices/" + id).header("X-User", "alice"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(120.0));
    }

    @Test
    void loginIsRequired() throws Exception {
        mvc.perform(get("/invoices")).andExpect(status().isBadRequest());
    }
}
