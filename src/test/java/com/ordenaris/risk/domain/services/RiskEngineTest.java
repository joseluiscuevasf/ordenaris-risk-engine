package com.ordenaris.risk.domain.services;

import com.ordenaris.risk.application.RiskEngine;
import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RiskEngineTest {

    @Test
    void deberiaRetornarAltoCuandoAlgunaReglaEsAlto() {

        // reglas
        DeudaAltaRule deudaRule = new DeudaAltaRule();
        EdadRule edadRule = new EdadRule();

        // motor con reglas
        RiskEngine engine = new RiskEngine(List.of(deudaRule, edadRule));

        // caso: deuda alta → ALTO
        RiskRequest request = new RiskRequest(2000, 5000, 30, true);

        RiskLevel result = engine.evaluate(request);

        assertEquals(RiskLevel.ALTO, result);
    }
    @Test
    void deberiaRetornarMedioCuandoNoHayAltoPeroHayMedio() {

        DeudaAltaRule deudaRule = new DeudaAltaRule();
        EdadRule edadRule = new EdadRule();

        RiskEngine engine = new RiskEngine(List.of(deudaRule, edadRule));

        // deuda baja pero menor de edad → MEDIO
        RiskRequest request = new RiskRequest(5000, 1000, 16, true);

        RiskLevel result = engine.evaluate(request);

        assertEquals(RiskLevel.MEDIO, result);
    }

    @Test
    void deberiaRetornarBajoCuandoTodasLasReglasSonBajas() {

        DeudaAltaRule deudaRule = new DeudaAltaRule();
        EdadRule edadRule = new EdadRule();

        RiskEngine engine = new RiskEngine(List.of(deudaRule, edadRule));

        // no hay ALTO y tampoco MEDIO
        RiskRequest request = new RiskRequest(5000, 1000, 30, true);

        RiskLevel result = engine.evaluate(request);

        assertEquals(RiskLevel.BAJO, result);
    }
}
