package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.DatosContablesProvider;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class EndeudamientoCriticoRule implements RiskRule{
    private final DatosContablesProvider datosContablesProvider;


    public EndeudamientoCriticoRule(DatosContablesProvider datosContablesProvider) {
        this.datosContablesProvider = datosContablesProvider;
    }

    @Override
    public RiskLevel evaluate(RiskRequest request) {
        BigDecimal pasivos = datosContablesProvider.getPasivos(request.getEmpresaId());
        BigDecimal activos = datosContablesProvider.getActivos(request.getEmpresaId());
        BigDecimal razon = pasivos.divide(activos,4, RoundingMode.HALF_UP);

        if (razon.compareTo(new BigDecimal(0.8))> 0){
            return RiskLevel.ALTO;

        }

        return RiskLevel.BAJO;
    }
}
