package com.pizzaflow.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // Allow all origins — tighten to specific origins (e.g. "http://localhost:5173") in production
        config.setAllowedOriginPatterns(List.of("*"));

        // All standard + custom request headers the browser may send
        config.setAllowedHeaders(List.of(
                "Origin",
                "Content-Type",
                "Accept",
                "Authorization",
                "X-Requested-With",
                "Access-Control-Request-Method",
                "Access-Control-Request-Headers"
        ));

        // All HTTP methods, including OPTIONS so the preflight is answered correctly
        config.setAllowedMethods(List.of(
                "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS", "HEAD"
        ));

        // Expose these headers to the browser JavaScript
        config.setExposedHeaders(List.of(
                "Access-Control-Allow-Origin",
                "Access-Control-Allow-Credentials"
        ));

        // Allow credentials (cookies / Authorization header)
        config.setAllowCredentials(true);

        // Cache the preflight result for 1 hour so the browser does not repeat OPTIONS every request
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Apply this CORS policy to every path the gateway serves
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
