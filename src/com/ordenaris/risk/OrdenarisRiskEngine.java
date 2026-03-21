package com.ordenaris.risk;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;
import com.ordenaris.risk.rules.RiskRule;

import java.util.List;

public class OrdenarisRiskEngine {
    private List<RiskRule> rules;

    public OrdenarisRiskEngine(List<RiskRule> rules) {
        this.rules = rules;
    }

    public RiskLevel evaluate (RiskRequest request){
        RiskLevel finalLevel = RiskLevel.BAJO;
        for (RiskRule rule : rules){
            RiskLevel result = rule.evaluate(request);
            if (result == RiskLevel.RECHAZADO){
                return RiskLevel.RECHAZADO;
            }
            if (result == RiskLevel.ALTO){
                finalLevel = RiskLevel.ALTO;
            } else if (result == RiskLevel.MEDIO && finalLevel == RiskLevel.BAJO) {
                finalLevel = RiskLevel.MEDIO;
            }
        }
        return finalLevel;
    }

}
