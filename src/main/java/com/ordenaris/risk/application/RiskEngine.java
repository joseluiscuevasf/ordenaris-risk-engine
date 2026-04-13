package com.ordenaris.risk.application;

import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;
import com.ordenaris.risk.domain.services.RiskRule;

import java.util.List;


public class RiskEngine {

    private final List<RiskRule> rules;

    public RiskEngine(List<RiskRule> rules) {
        this.rules = rules;
    }

    public RiskLevel evaluate(RiskRequest request) {
        boolean hayMedio = false;

        for (RiskRule rule : rules) {

            RiskLevel result = rule.evaluate(request);

            if (result == RiskLevel.ALTO) {
                return RiskLevel.ALTO;
            }

            if (result == RiskLevel.MEDIO) {
                hayMedio = true;
            }
        }

        if (hayMedio) {
            return RiskLevel.MEDIO;
        }

        return RiskLevel.BAJO;

    }
}
