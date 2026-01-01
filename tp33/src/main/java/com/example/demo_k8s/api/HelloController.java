package com.example.demo_k8s.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Contrôleur REST pour le TP33
 * Retourne un message personnalisé depuis la configuration
 */
@RestController
public class HelloController {

    @Value("${APP_MESSAGE:Bonjour depuis la valeur par défaut}")
    private String appMessage;

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        // Retourne un message et un statut pour le TP33
        return Map.of(
                "message", appMessage,
                "status", "OK TP33"
        );
    }
}
