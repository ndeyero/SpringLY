package sn.edu.isepdiamnadio.dbe.GestionScolarite.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class MainController {

    @GetMapping("/")
    public Map<String, Object> getApiInfo() {
        Map<String, Object> apiInfo = new HashMap<>();
        apiInfo.put("application", "Gestion Scolarité ISEP Diamnadio");
        apiInfo.put("version", "1.0.0");
        apiInfo.put("description", "API de gestion de la scolarité pour l'ISEP Diamnadio");
        apiInfo.put("endpoints", Map.of(
            "apprenants", "/apprenants",
            "enseignants", "/enseignants", 
            "formateurs", "/formateurs"
        ));
        apiInfo.put("status", "running");
        return apiInfo;
    }

    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "Application is running successfully");
        return health;
    }
}
