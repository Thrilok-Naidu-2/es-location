package com.marksandspencer.es.webservice;

import io.micronaut.runtime.Micronaut;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "es-location-service",
                version = "${api.version}",
                description = "${openapi.description}",
                contact = @Contact(name = "Enterprise-Services", email = "grp-esdataservcies@mnscorp.onmicrosoft.com")
        ),

        servers = @Server(
                url = "https://location-service-stage-eun.ies.apps.mnscorpdev.net:443", // subject to correction
                description = "ES-Location-Service SIT endpoint "
        )
)
public class Application {
    public static void main(String[] args) {
        Micronaut.run(Application.class, args);
    }
}