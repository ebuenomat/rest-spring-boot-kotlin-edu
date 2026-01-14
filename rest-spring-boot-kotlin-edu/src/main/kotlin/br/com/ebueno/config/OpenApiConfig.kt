package br.com.ebueno.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.info.License
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun customOpenApi(): OpenAPI {
        return OpenAPI().info(
            Info().title("RESTful api with kotlin").version("v1").description("test").termsOfService("https://pub.ebueno.com.br/meus-times").license(
                License().name("Apache 2.0").url("https://pub.ebueno.com.br/meus-times")
            )
        )
    }
}