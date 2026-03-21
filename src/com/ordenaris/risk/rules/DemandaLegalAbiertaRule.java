package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.VerificacionLegalProvider;

public class DemandaLegalAbiertaRule implements RiskRule{
    private final VerificacionLegalProvider verificacionLegalProvider;


    public DemandaLegalAbiertaRule(VerificacionLegalProvider verificacionLegalProvider) {
        this.verificacionLegalProvider = verificacionLegalProvider;
    }

    @Override
    public RiskLevel evaluate(RiskRequest request) {
        boolean tieneJuicioAbierto = verificacionLegalProvider.tieneJucioMercantilAbierto(request.getEmpresaId());

        if (tieneJuicioAbierto){
            return RiskLevel.ALTO;
        }
        return RiskLevel.BAJO;
    }
}
