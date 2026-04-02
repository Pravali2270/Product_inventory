package com.pravallika.inventory.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
public class SwaggerConfig {

    /*
    Swagger (OpenAPI 3) is a tool that:
    Automatically generates API documentation
    Allows you to test APIs from a UI (no Postman needed)
    Shows request/response structure
    Makes your project look professional
    In Spring Boot, we use: springdoc-openapi
     */

/*
    @Bean
    public OpenAPI inventoryAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Product Catalog & Inventory API")
                        .description("Backend APIs for Product, Category & Inventory Management System")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Pravallika")
                                .email("your-email@example.com")
                                .url("https://github.com/yourgithub"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }

 */

    }
