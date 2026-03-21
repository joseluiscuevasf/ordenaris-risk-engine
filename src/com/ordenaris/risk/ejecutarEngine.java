package com.ordenaris.risk;

import com.ordenaris.risk.model.ProductoFinanciero;
import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.providers.DatosContablesProvider;
import com.ordenaris.risk.providers.EmpresaProvider;
import com.ordenaris.risk.providers.HistorialPagosProvider;
import com.ordenaris.risk.providers.VerificacionLegalProvider;
import com.ordenaris.risk.rules.AltaSolicitudVsVentasRule;
import com.ordenaris.risk.rules.DemandaLegalAbiertaRule;
import com.ordenaris.risk.rules.DeudaActivaRule;
import com.ordenaris.risk.rules.EmpresaNuevaRule;
import com.ordenaris.risk.rules.EndeudamientoCriticoRule;
import com.ordenaris.risk.rules.HistorialExcelenteRule;
import com.ordenaris.risk.rules.ProductoEstrictoRule;
import com.ordenaris.risk.rules.RiskRule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ejecutarEngine {

    public static void main(String[] args) {

        HistorialPagosProvider historialProvider = new HistorialPagosProvider() {
            @Override
            public boolean tieneDeudaMayor90Dias(String empresaId) {
                return false;
            }

            @Override
            public boolean historialExcelente(String empresaId) {
                return true;
            }
        };

        DatosContablesProvider datosContablesProvider = new DatosContablesProvider() {
            @Override
            public BigDecimal getVentasPromedio(String empresaId) {
                return new BigDecimal("100000");
            }

            @Override
            public BigDecimal getPasivos(String empresaId) {
                return new BigDecimal("50000");
            }

            @Override
            public BigDecimal getActivos(String empresaId) {
                return new BigDecimal("100000");
            }
        };

        EmpresaProvider empresaProvider = new EmpresaProvider() {
            @Override
            public LocalDate getFechaConstitucion(String empresaId) {
                return LocalDate.now().minusMonths(12);
            }
        };

        VerificacionLegalProvider verificacionLegalProvider = new VerificacionLegalProvider() {

            @Override
            public boolean tieneJucioMercantilAbierto(String empresaId) {
                return false;
            }


        };

        RiskRule regla1 = new DeudaActivaRule(historialProvider);
        RiskRule regla2 = new AltaSolicitudVsVentasRule(datosContablesProvider);
        RiskRule regla3 = new EmpresaNuevaRule(empresaProvider);
        RiskRule regla4 = new EndeudamientoCriticoRule(datosContablesProvider);
        RiskRule regla5 = new HistorialExcelenteRule(historialProvider);
        RiskRule regla6 = new DemandaLegalAbiertaRule(verificacionLegalProvider);
        RiskRule regla7 = new ProductoEstrictoRule();

        OrdenarisRiskEngine engine = new OrdenarisRiskEngine(List.of(
                regla1,
                regla2,
                regla3,
                regla4,
                regla5,
                regla6,
                regla7
        ));

        RiskRequest request = new RiskRequest(
                "empresa123",
                new BigDecimal("900000"),
                ProductoFinanciero.ARRENDAMIENTO_FINANCIERO,
                LocalDate.now()
        );

        RiskLevel resultado = engine.evaluate(request);
        System.out.println("Resultado final: " + resultado);
    }
}
