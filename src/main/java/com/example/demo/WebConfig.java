package com.example.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import com.example.demo.model.Location;
import com.example.demo.model.Measurement;

@Configuration
public class WebConfig implements RepositoryRestConfigurer {

    private static final Logger log = LoggerFactory.getLogger(WebConfig.class);

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        // Zezwolenie na zapytania z Angulara (localhost:4200)
        cors.addMapping("/**")
                .allowedOrigins("http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS");

        // Wystawienie pól 'id' w JSON-ie (potrzebne dla Angulara)
        config.exposeIdsFor(Location.class, Measurement.class);
    }

    @Bean
    public Filter requestLoggingFilter() {
        return (ServletRequest request, ServletResponse response, FilterChain chain) -> {
            HttpServletRequest req = (HttpServletRequest) request;
            log.info(">>> WYWOŁANIE BACKENDU: {} {}", req.getMethod(), req.getRequestURI());
            chain.doFilter(request, response);
        };
    }
}