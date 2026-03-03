package com.ironhack.labjavaadvanceddipostman.config;

import com.ironhack.labjavaadvanceddipostman.service.EarlyBirdDiscountService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DiscountConfig {
    @Bean
    @ConditionalOnProperty(name = "feature.earlybird.enabled", havingValue = "true")
    public EarlyBirdDiscountService discountService() {
        return new EarlyBirdDiscountService();
    }
}
