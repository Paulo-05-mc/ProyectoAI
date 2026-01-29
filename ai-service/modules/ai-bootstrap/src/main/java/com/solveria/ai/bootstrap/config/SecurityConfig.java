package com.solveria.ai.bootstrap.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.util.Arrays;

/**
 * Security configuration. No global permitAll.
 * - Actuator health/info: always permitted.
 * - Swagger (v3/api-docs, swagger-ui): permitted ONLY when profile "dev" is active.
 * - All other paths: require authentication (HTTP Basic in dev; JWT reserved for later).
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, Environment env) throws Exception {
        boolean dev = Arrays.asList(env.getActiveProfiles()).contains("dev");

        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(a -> {
                    a.requestMatchers(
                                    new AntPathRequestMatcher("/actuator/health"),
                                    new AntPathRequestMatcher("/actuator/health/**"),
                                    new AntPathRequestMatcher("/actuator/info"),
                                    new AntPathRequestMatcher("/actuator/info/**")
                            ).permitAll();
                    if (dev) {
                        a.requestMatchers(
                                        new AntPathRequestMatcher("/v3/api-docs/**"),
                                        new AntPathRequestMatcher("/swagger-ui/**"),
                                        new AntPathRequestMatcher("/swagger-ui.html")
                                ).permitAll();
                    }
                    a.anyRequest().authenticated();
                })
                .httpBasic(basic -> {});

        // TODO(Paso seguridad): Activar JWT Resource Server cuando IAM esté conectado.
        // 1. Configurar spring.security.oauth2.resourceserver.jwt.issuer-uri (o jwk-set-uri).
        // 2. Descomentar y encadenar:
        //    .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        //    .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
        // 3. Sustituir .httpBasic() por la configuración JWT en el chain.

        return http.build();
    }
}
