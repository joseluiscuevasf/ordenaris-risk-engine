package com.ordenaris.risk.infrastructure.config;

import com.ordenaris.risk.application.RiskEngine;
import com.ordenaris.risk.domain.services.DeudaAltaRule;
import com.ordenaris.risk.domain.services.EdadRule;
import com.ordenaris.risk.domain.services.RiskRule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class RiskConfig {


    @Bean
    public RiskEngine riskEngine() {
        List<RiskRule> rules = List.of(
                new DeudaAltaRule(),
                new EdadRule()
        );

        return new RiskEngine(rules);
    }
}
