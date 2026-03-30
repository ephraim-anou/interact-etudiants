package fr.techline.interact.controller;

import fr.techline.interact.service.InterventionService;
import fr.techline.interact.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InterventionApiController {

    private final InterventionService interventionService;
    private final JwtService jwtService;

    public InterventionApiController(InterventionService interventionService,
                                     JwtService jwtService) {
        this.interventionService = interventionService;
        this.jwtService = jwtService;
    }

    @GetMapping("/interventions")
    public ResponseEntity<?> getInterventions(HttpServletRequest request) {

        // 1. Chercher le cookie jwt
        String token = null;
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (cookie.getName().equals("jwt")) {
                    token = cookie.getValue();
                }
            }
        }

        // 2. Pas de cookie → 401
        if (token == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Token manquant");
        }

        // 3. Token invalide → 401
        if (!jwtService.isTokenValid(token)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Token invalide ou expiré");
        }

        // 4. Retourner les interventions
        return ResponseEntity.ok(interventionService.getAll());
    }
}