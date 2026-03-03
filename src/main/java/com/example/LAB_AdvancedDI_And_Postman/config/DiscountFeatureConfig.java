package com.example.LAB_AdvancedDI_And_Postman.config;

import com.example.LAB_AdvancedDI_And_Postman.service.EarlyBirdDiscountService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DiscountFeatureConfig {
    @Bean
    @ConditionalOnProperty(
            value="feature.earlybird.enabled",
            havingValue = "true",
            matchIfMissing = false
    )
    public EarlyBirdDiscountService discountService(){
        return new EarlyBirdDiscountService();
    }

}
