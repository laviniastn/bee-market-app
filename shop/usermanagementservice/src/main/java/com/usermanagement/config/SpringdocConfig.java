package com.usermanagement.config;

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

//    @Bean
//    public GroupedOpenApi groupedOpenApiByUsers(){
//        String [] paths = {"/users/**"};
//        return GroupedOpenApi.builder()
//                .group("Users Operations")
//                .pathsToMatch(paths)
//                .build();
//    }

    @Bean
    public GroupedOpenApi groupedOpenApiByRoles(){
        String [] paths = {"/roles/**"};
        return GroupedOpenApi.builder()
                .group("Roles Operations")
                .pathsToMatch(paths)
                .build();
    }

//    @Bean
//    public GroupedOpenApi groupedOpenApiByAuth(){
//        String [] paths = {"/auth/**"};
//        return GroupedOpenApi.builder()
//                .group("Auth Operations")
//                .pathsToMatch(paths)
//                .build();
//    }
}
