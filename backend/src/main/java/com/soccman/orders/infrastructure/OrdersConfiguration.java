package com.soccman.orders.infrastructure;

import com.soccman.orders.domain.PolicyService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrdersConfiguration {
    @Bean
    PolicyService policyService() {
        return new PolicyService();
    }
}
