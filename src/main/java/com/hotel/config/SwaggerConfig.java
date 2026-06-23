package com.hotel.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Reserva de Hotéis")
                        .version("1.0.0")
                        .description("Sistema REST para reserva de quartos de hotel, " +
                                "demonstrando padrões de projeto (Factory, Decorator, Observer, " +
                                "Chain of Responsibility, Adapter, Facade, Strategy).")
                        .contact(new Contact()
                                .name("Hotel Reservation Team")
                                .email("contato@hotel.com")));
    }
}
