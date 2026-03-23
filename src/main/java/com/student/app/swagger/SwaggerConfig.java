package com.student.app.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.student.app.properties.SwaggerProperties;

@Configuration
public class SwaggerConfig {


	private final SwaggerProperties swaggerProperties;

	SwaggerConfig(SwaggerProperties appProperties) {
		this.swaggerProperties = appProperties;
	}

	@Bean
    public OpenAPI SwaggerConfig() {
        return new OpenAPI()
            .info(new Info()
                .title(swaggerProperties.getTitle())
                .version(swaggerProperties.getVersion())
                .description(swaggerProperties.getDescription()));
    }
}
