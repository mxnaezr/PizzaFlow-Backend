package com.pizzaflow.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class GatewayConfig {

    @Bean
    public RouterFunction<ServerResponse> employeeRoute() {
        return route("employee-service")
                .route(path("/employees/**"), http())
                .before(uri("http://localhost:8081"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> itemRoute() {
        return route("item-service")
                .route(path("/items/**"), http())
                .before(uri("http://localhost:8082"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> ingredientRoute() {
        return route("ingredient-service")
                .route(path("/ingredients/**"), http())
                .before(uri("http://localhost:8083"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderRoute() {
        return route("order-service")
                .route(path("/orders/**"), http())
                .before(uri("http://localhost:8084"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> tableRoute() {
        return route("table-service")
                .route(path("/tables/**"), http())
                .before(uri("http://localhost:8085"))
                .build();
    }
}
