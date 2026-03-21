package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.HistorialPagosProvider;

public class HistorialExcelenteRule implements RiskRule{
    private final HistorialPagosProvider historialPagosProvider;


    public HistorialExcelenteRule(HistorialPagosProvider historialPagosProvider) {
        this.historialPagosProvider = historialPagosProvider;
    }

    @Override
    public RiskLevel evaluate(RiskRequest request) {
        boolean historialExcelente = historialPagosProvider.historialExcelente(request.getEmpresaId());
        if (historialExcelente){
            return RiskLevel.BAJO;
        }

        return RiskLevel.MEDIO;
    }
}
