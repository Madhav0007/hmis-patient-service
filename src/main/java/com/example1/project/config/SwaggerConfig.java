package com.example1.project.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Authorization Service", version = "0.0.1-SNAPSHOT"),
		servers = {
				@Server(url = "/", description = "Citizen API URL")
		})
@SecurityScheme(
		name = "authorization",
		type = SecuritySchemeType.HTTP,
		scheme = "bearer"
)
public class SwaggerConfig {
}
