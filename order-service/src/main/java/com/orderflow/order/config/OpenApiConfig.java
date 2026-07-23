package com.orderflow.order.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI configuration for the Order Service.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "OrderFlow Order Service API",
                version = "v1",
                description = "APIs for creating and retrieving orders",
                contact = @Contact(name = "OrderFlow Team"),
                license = @License(name = "Apache 2.0")
        )
)
public class OpenApiConfig {
}
