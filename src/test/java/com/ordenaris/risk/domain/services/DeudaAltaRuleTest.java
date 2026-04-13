package com.ordenaris.risk.domain.services;

import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DeudaAltaRuleTest {

    @Test
    void deberiaRetornarAltoCuandoDeudaEsMayorQueIngresos() {

        // Crear regla
        DeudaAltaRule rule = new DeudaAltaRule();

        // Crear datos de prueba
        RiskRequest request = new RiskRequest(2000, 5000, 30, true);

        // Ejecutar
        RiskLevel result = rule.evaluate(request);

        // Verificar
        assertEquals(RiskLevel.ALTO, result);
    }

    @Test
    void deberiaRetornarBajoCuandoDeudaEsMenorQueIngresos() {

        DeudaAltaRule rule = new DeudaAltaRule();

        RiskRequest request = new RiskRequest(5000, 2000, 30, true);

        RiskLevel result = rule.evaluate(request);

        assertEquals(RiskLevel.BAJO, result);
    }
}
