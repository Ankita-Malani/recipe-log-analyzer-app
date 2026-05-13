package com.cgi.app.common.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {

        return new OpenAPI()
                .info(new Info()
                        .title("Recipe + Log Analyzer APIs")
                        .description("Distributed log analysis and recipe APIs")
                        .version("1.0")
                        .contact(new Contact()
                                .name("")
                                .email("")
                        )
                )
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"));
    }
}
