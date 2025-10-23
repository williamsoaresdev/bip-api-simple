package com.bip.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.bip")
@EntityScan("com.bip.infrastructure.repositories")
@EnableJpaRepositories("com.bip.infrastructure.repositories")
public class BipApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BipApiApplication.class, args);
    }
}