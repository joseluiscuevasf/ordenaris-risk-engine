package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.ProductoFinanciero;
import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;

public class ProductoEstrictoRule implements RiskRule{

    @Override
    public RiskLevel evaluate(RiskRequest request) {
        if (request.getProductoFinanciero() == ProductoFinanciero.ARRENDAMIENTO_FINANCIERO){
            return RiskLevel.MEDIO;
        }
        return RiskLevel.BAJO;
    }
}
