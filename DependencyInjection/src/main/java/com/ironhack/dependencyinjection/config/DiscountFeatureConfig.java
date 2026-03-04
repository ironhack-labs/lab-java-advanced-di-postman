package com.ironhack.dependencyinjection.config;

import com.ironhack.dependencyinjection.service.EarlyBirdDiscountService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class DiscountFeatureConfig {

    @Bean
    @ConditionalOnProperty(name = " feature.earlybird.enabled " , havingValue = "true")
    public EarlyBirdDiscountService earlyBirdDiscountService(){
        return new EarlyBirdDiscountService() ;
    }
}
