package org.didiermej.logistic_fleet.common.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Logistics Fleet Management API",
                version = "2.0.0",
                description = "RESTful API with Hexagonal Architecture and CQRS/Mediator for managing logistics drivers, vehicles, routes, and maintenance operations.",
                contact = @Contact(
                        name = "Alejandrox27",
                        email = "didieralejandromejia82@gmail.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Local Development Server"
                )
        },
        tags = {
                @Tag(name = "Drivers", description = "Operations related to driver management, status, and licenses"),
                @Tag(name = "Vehicles", description = "Operations related to fleet vehicle management and status changes"),
                @Tag(name = "Maintenances", description = "Operations for vehicle maintenance tracking and monthly cost analytics"),
                @Tag(name = "Routes", description = "Operations for route planning, creation, updates, and completion")
        }
)
@Configuration
public class OpenAPIConfig {
}
