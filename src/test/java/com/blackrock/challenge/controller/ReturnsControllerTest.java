package com.blackrock.challenge.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.blackrock.challenge.dto.ReturnsRequestDTO;
import com.blackrock.challenge.service.ReturnsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReturnsController.class)
public class ReturnsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReturnsService returnsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCalculateNpsReturns() throws Exception {
        ReturnsRequestDTO request = ReturnsRequestDTO.builder()
                .age(29)
                .wage(600000)
                .inflation(5.5)
                .q(Collections.emptyList())
                .p(Collections.emptyList())
                .k(Collections.emptyList())
                .transactions(Collections.emptyList())
                .build();

        mockMvc.perform(post("/blackrock/challenge/v1/returns/nps")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }
}
