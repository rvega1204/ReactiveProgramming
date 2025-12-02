package com.rvg.ReactiveProgramming.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

/**
 * Configuration class that enables Spring Data Reactive MongoDB repositories.
 *
 * <p>This configuration activates repository support for reactive MongoDB by
 * using the {@code @EnableReactiveMongoRepositories} annotation. When enabled,
 * Spring will scan the application's packages for interfaces that extend
 * reactive repository types (for example, {@code ReactiveCrudRepository}) and
 * will create reactive implementations backed by the MongoDB reactive driver.</p>
 *
 * <p>Usage notes:
 * <ul>
 *   <li>Define your reactive repository interfaces in this package or subpackages.</li>
 *   <li>Configure MongoDB connection properties in {@code application.properties}
 *       (for example, {@code spring.data.mongodb.uri}).</li>
 *   <li>Avoid blocking calls inside reactive pipelines; use reactive drivers and
 *       non-blocking APIs throughout the reactive stack.</li>
 * </ul>
 * </p>
 *
 * @see org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories
 * @since 0.0.1
 */
@Configuration
@EnableReactiveMongoRepositories
public class DatabaseConfiguration {

}
