package com.Book.BookPlatform.config;



import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bookPlatformOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("BookPlatform API")
                        .description("Book Management REST API")
                        .version("1.0.0"));
    }
}
