package com.accenture.franchise.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@Configuration
@EnableReactiveMongoRepositories(basePackages = "com.accenture.franchise.infrastructure.persistence.mongo")
public class MongoConfig {
    // Spring Boot autoconfigura ReactiveMongoClient desde application.yml
    // usando spring.data.mongodb.uri — no se necesita configuración manual
}
