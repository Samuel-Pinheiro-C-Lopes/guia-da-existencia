package io.github.samuelpinheiroclopes.guia_da_existencia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Guia da Existência")
                        .version("1.0")
                        .description("Documentação da API para consulta inteligente à Bíblia via RAG."));
    }
}