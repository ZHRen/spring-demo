package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HealthController.class)
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthEndpointReturns200() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk());
    }

    @Test
    void healthEndpointReturnsJsonContentType() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void healthEndpointReturnsStatusUp() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void healthEndpointReturnsCorrectService() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(jsonPath("$.service").value("spring-demo"));
    }

    @Test
    void healthEndpointReturnsIso8601Timestamp() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.timestamp").value(org.hamcrest.Matchers.matchesPattern(
                        "\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d+Z")));
    }
}
