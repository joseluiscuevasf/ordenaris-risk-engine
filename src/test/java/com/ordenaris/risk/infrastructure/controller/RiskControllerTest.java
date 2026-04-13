package com.ordenaris.risk.infrastructure.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class RiskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deberiaRetornarAltoDesdeElEndpoint() throws Exception {

        String json = """
        {
          "deuda": 5000,
          "ingresos": 2000,
          "edad": 30
        }
        """;

        mockMvc.perform(post("/risk/evaluate")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultado").value("ALTO"))
                .andExpect(jsonPath("$.mensaje").value("Evaluación realizada correctamente"));
    }
}