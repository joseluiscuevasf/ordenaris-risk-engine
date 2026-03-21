package com.ordenaris.risk.rules;

import com.ordenaris.risk.model.RiskLevel;
import com.ordenaris.risk.model.RiskRequest;

public interface RiskRule {
    RiskLevel evaluate(RiskRequest request);
}
