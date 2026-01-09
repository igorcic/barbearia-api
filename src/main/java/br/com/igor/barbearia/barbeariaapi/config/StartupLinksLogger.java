package br.com.igor.barbearia.barbeariaapi.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupLinksLogger {

    private final Environment env;

    public StartupLinksLogger(Environment env) {
        this.env = env;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
        String port = env.getProperty("server.port", "8080");
        System.out.println("========================================");
        System.out.println("Swagger UI: http://localhost:" + port + "/swagger");
        System.out.println("OpenAPI:    http://localhost:" + port + "/api-docs");
        System.out.println("========================================");
    }
}
