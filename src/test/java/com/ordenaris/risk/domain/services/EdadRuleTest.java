package com.ordenaris.risk.domain.services;

import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EdadRuleTest {

    @Test
    void deberiaRetornarAltoCuandoEsMenorDeEdad() {

        EdadRule rule = new EdadRule();

        RiskRequest request = new RiskRequest(3000, 1000, 16, true);

        RiskLevel result = rule.evaluate(request);

        assertEquals(RiskLevel.MEDIO, result);
    }

    @Test
    void deberiaRetornarBajoCuandoEsMayorDeEdad() {

        EdadRule rule = new EdadRule();

        RiskRequest request = new RiskRequest(3000, 1000, 25, true);

        RiskLevel result = rule.evaluate(request);

        assertEquals(RiskLevel.BAJO, result);
    }
}