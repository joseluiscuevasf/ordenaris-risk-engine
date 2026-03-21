package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.HistorialPagosProvider;

public class DeudaActivaRule implements RiskRule {
    private HistorialPagosProvider historialPagosProvider;

    public DeudaActivaRule(HistorialPagosProvider historialPagosProvider) {
        this.historialPagosProvider = historialPagosProvider;
    }

    @Override
    public RiskLevel evaluate(RiskRequest request) {
       String empresa = request.getEmpresaId();
        boolean tieneDeuda = historialPagosProvider.tieneDeudaMayor90Dias(empresa);
        if (tieneDeuda) {
            return RiskLevel.RECHAZADO;
        }

        return RiskLevel.BAJO;

    }

}
