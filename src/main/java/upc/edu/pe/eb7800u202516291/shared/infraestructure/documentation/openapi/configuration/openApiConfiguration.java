package upc.edu.pe.eb7800u202516291.shared.infraestructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for the OpenAPI documentation.
 */
@Configuration
public class openApiConfiguration {

    @Bean
    public OpenAPI leoLabsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("LeoLabs Platform API")
                        .description("API for managing satellite profiles and orbital maneuver requests.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("LeoLabs Platform")));
    }
}