package com.bip.infrastructure.configuration;

import com.bip.domain.services.TransferenciaService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfiguration {
    
    @Bean
    public TransferenciaService transferenciaService() {
        return new TransferenciaService();
    }
}