package com.ordenaris.risk.infrastructure.controller;

import com.ordenaris.risk.application.RiskEngine;
import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;
import com.ordenaris.risk.infrastructure.dto.RiskRequestDTO;
import com.ordenaris.risk.infrastructure.dto.RiskResponseDTO;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/risk")
public class RiskController {
    private static final Logger log = LoggerFactory.getLogger(RiskController.class);
    private final RiskEngine engine;

    public RiskController(RiskEngine engine) {
        this.engine = engine;
    }

    @PostMapping("/evaluate")
    public RiskResponseDTO evaluate(@RequestBody RiskRequestDTO dto) {

        try {

            log.info("Evaluando riesgo → deuda: {}, ingresos: {}, edad: {}",
                    dto.getDeuda(),
                    dto.getIngresos(),
                    dto.getEdad());


            RiskRequest request = new RiskRequest();
            request.setDeuda(dto.getDeuda());
            request.setIngresos(dto.getIngresos());
            request.setEdad(dto.getEdad());

            RiskLevel result = engine.evaluate(request);

            return new RiskResponseDTO(
                    result.name(),
                    "Evaluación realizada correctamente"
            );

        } catch (Exception e) {

            log.error("Error evaluando riesgo", e);

            return new RiskResponseDTO(
                    "ERROR",
                    "Ocurrió un error en la evaluación"
            );
        }
    }}