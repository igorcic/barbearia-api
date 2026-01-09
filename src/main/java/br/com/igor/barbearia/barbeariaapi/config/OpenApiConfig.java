package br.com.igor.barbearia.barbeariaapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI barbeariaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Barbearia API")
                        .description("API para sistema de agendamento de barbearia")
                        .version("v1"));
    }
}
