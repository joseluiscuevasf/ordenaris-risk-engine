package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.EmpresaProvider;

import java.time.LocalDate;
import java.time.Period;

public class EmpresaNuevaRule implements RiskRule{
    private final EmpresaProvider empresaProvider;


    public EmpresaNuevaRule(EmpresaProvider empresaProvider) {
        this.empresaProvider = empresaProvider;
    }

    @Override
    public RiskLevel evaluate(RiskRequest request) {
        LocalDate fechaDeConstitutcion = empresaProvider.getFechaConstitucion(request.getEmpresaId());
        LocalDate hoy = LocalDate.now();
        Period antiguedad = Period.between(fechaDeConstitutcion, hoy);
        int mesesTotales = antiguedad.getYears() * 12 + antiguedad.getMonths();
        if (mesesTotales<18){
            return RiskLevel.MEDIO;
        }
        return null;


    }

}
