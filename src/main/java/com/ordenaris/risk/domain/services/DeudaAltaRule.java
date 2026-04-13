package com.ordenaris.risk.domain.services;

import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;

public class DeudaAltaRule implements RiskRule{

    @Override
    public RiskLevel evaluate(RiskRequest request) {

        if(request.getDeuda() > request.getIngresos()){
        return RiskLevel.ALTO;
    }

    return RiskLevel.BAJO;
}
}