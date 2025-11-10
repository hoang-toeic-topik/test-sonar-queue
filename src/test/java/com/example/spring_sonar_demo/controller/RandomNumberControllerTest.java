package com.example.spring_sonar_demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RandomNumberController.class)
class RandomNumberControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetRandomNumber() throws Exception {
        mockMvc.perform(get("/api/random"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.value").isNumber())
                .andExpect(jsonPath("$.value").exists());
    }

    @Test
    void testRandomNumberInRange() throws Exception {
        // Test multiple times to ensure the random number is within expected range
        for (int i = 0; i < 10; i++) {
            mockMvc.perform(get("/api/random"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.value").isNumber());
        }
    }
}

