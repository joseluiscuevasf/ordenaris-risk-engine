package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.DatosContablesProvider;

import java.math.BigDecimal;

public class AltaSolicitudVsVentasRule implements RiskRule{

    private final DatosContablesProvider datosContablesProvider;

    public AltaSolicitudVsVentasRule(DatosContablesProvider datosContablesProvider) {
        this.datosContablesProvider = datosContablesProvider;
    }

    @Override
    public RiskLevel evaluate(RiskRequest request) {
        BigDecimal ventasPromedio = datosContablesProvider.getVentasPromedio(request.getEmpresaId());
        BigDecimal limite = ventasPromedio.multiply(BigDecimal.valueOf(8));
        if (request.getMontoSolicitado().compareTo(limite) > 0){
            return RiskLevel.ALTO;
        }


        return RiskLevel.BAJO;
    }
}
