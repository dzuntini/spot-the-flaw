package com.example.documents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class DocumentsTest {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private ExportService exportService;

    @Test
    void eachTenantSeesItsOwnDocuments() throws Exception {
        mvc.perform(post("/documents").header("X-Tenant", "ACME").param("title", "Contract ACME"))
                .andExpect(status().isCreated());
        mvc.perform(post("/documents").header("X-Tenant", "GLOBEX").param("title", "Contract GLOBEX"))
                .andExpect(status().isCreated());

        mvc.perform(get("/documents").header("X-Tenant", "ACME"))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0]").value("Contract ACME"));
    }

    @Test
    void exportUsesTheCurrentTenant() throws Exception {
        mvc.perform(post("/documents").header("X-Tenant", "INITECH").param("title", "Contract INITECH"));

        TenantContext.set("INITECH");
        assertThat(exportService.export().get()).isEqualTo("Contract INITECH");
    }
}
