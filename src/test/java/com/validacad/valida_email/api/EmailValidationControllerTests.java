package com.validacad.valida_email.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmailValidationControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsValidationResultsInInputOrder() throws Exception {
        mockMvc.perform(post("/api/emails/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[\"ana@example.com\", \"nao-e-email\", 42, null]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(4))
                .andExpect(jsonPath("$[0].email").value("ana@example.com"))
                .andExpect(jsonPath("$[0].valid").value(true))
                .andExpect(jsonPath("$[1].email").value("nao-e-email"))
                .andExpect(jsonPath("$[1].valid").value(false))
                .andExpect(jsonPath("$[2].email").value(42))
                .andExpect(jsonPath("$[2].valid").value(false))
                .andExpect(jsonPath("$[3].email").doesNotExist())
                .andExpect(jsonPath("$[3].valid").value(false));
    }

    @Test
    void rejectsNonArrayPayload() throws Exception {
        mockMvc.perform(post("/api/emails/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"ana@example.com\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void exposesOpenApiDocumentation() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Valida E-mail API"))
                .andExpect(jsonPath("$.paths['/api/emails/validate'].post.summary")
                        .value("Valida uma lista de endereços de e-mail"))
                .andExpect(jsonPath("$.paths['/api/emails/validate'].post.responses['200']")
                        .exists())
                .andExpect(jsonPath("$.paths['/api/emails/validate'].post.responses['400']")
                        .exists());
    }
}
