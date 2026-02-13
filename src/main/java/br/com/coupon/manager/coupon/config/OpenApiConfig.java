package br.com.coupon.manager.coupon.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI couponOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API de Cupons")
                .description("API para gestão de cupons: criação (código 6 caracteres alfanuméricos, valor mínimo 0,5, data não no passado), consulta por ID e exclusão lógica (soft delete).")
                .version("1.0"));
    }
}
