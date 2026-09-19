package com.beeproducts.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition
@Configuration
public class SpringdocConfig {

    @Bean
    public OpenAPI baseOpenAPI() {

        return new OpenAPI()
                .info(new Info().title("Spring Doc").version("1.0.0").description("Spring doc"));
    }

    @Bean
    public GroupedOpenApi groupedOpenApiByUsers(){
        String [] paths = {"/products/**"};
        return GroupedOpenApi.builder()
                .group("Products Operations")
                .pathsToMatch(paths)
                .build();
    }

    @Bean
    public GroupedOpenApi groupedOpenApiByRoles(){
        String [] paths = {"/categories/**"};
        return GroupedOpenApi.builder()
                .group("Categories Operations")
                .pathsToMatch(paths)
                .build();
    }

}
