package com.ordenaris.risk.domain.services;

import com.ordenaris.risk.domain.model.RiskLevel;
import com.ordenaris.risk.domain.model.RiskRequest;

public interface RiskRule {

    RiskLevel evaluate(RiskRequest request);
}
