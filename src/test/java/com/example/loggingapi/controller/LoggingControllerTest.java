package com.example.loggingapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LoggingController.class)
class LoggingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void receiveKongLogs_ShouldReturnStatusTrue() throws Exception {
        String mockKongPayload = "{\n  \"latencies\": {\n    \"kong\": 2\n  }\n}";

        mockMvc.perform(post("/logging/logs")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mockKongPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));
    }
}
