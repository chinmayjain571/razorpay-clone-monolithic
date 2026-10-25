package com.project.razorpay.operations.settlement;

import com.project.razorpay.common.enums.ChaosMode;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "settlement.simulator")
@Getter
@Setter
public class SettlementSimulatorConfig {

    private int pollIntervalMs = 5000;
    private ChaosMode chaosMode = ChaosMode.NORMAL;
    private int minDelaySeconds = 2;
    private int maxDelaySeconds = 8;
    private int successRate = 90;
}
