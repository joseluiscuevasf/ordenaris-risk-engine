package com.ordenaris.risk.domain.services;

import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;

public class EdadRule implements RiskRule {

    @Override
    public RiskLevel evaluate(RiskRequest request) {
       if (request.getEdad() < 25){
           return RiskLevel.MEDIO;
       }

        return RiskLevel.BAJO;
    }
}
