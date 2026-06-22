package com.inditex.pricesms.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Configuración de JPA/Hibernate para el acceso a datos.
 */
@Configuration
@EnableJpaRepositories(
    basePackages = "com.inditex.pricesms.infrastructure.persistence.repository"
)
@EnableJpaAuditing
public class JpaConfig {
}
