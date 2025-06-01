package br.com.NoctisTI.Invecta.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final Logger logger = LoggerFactory.getLogger(SwaggerConfig.class);

    public SwaggerConfig() {
        logger.info("OpenApiConfig initialized successfully for Invecta");
    }

    @Bean
    public OpenAPI customOpenAPI() {
        logger.info("Configuring OpenAPI documentation for Invecta");
        return new OpenAPI()
                .components(new Components().addSecuritySchemes("basicScheme",
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")))
                .info(new Info()
                        .title("Invecta Inventory Management API")
                        .description("Sistema de controle de estoque, pedidos, produtos, clientes e fornecedores para a empresa Mundo das Tendas.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipe Invecta")
                                .email("contato@invecta.com.br")
                                .url("https://www.mundodastendas.com.br")));
    }
}
