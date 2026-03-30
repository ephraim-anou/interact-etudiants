package fr.techline.interact.controller;

import fr.techline.interact.controller.dto.LoginRequest;
import fr.techline.interact.domain.Utilisateur;
import fr.techline.interact.repository.UtilisateurRepository;
import fr.techline.interact.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;
import java.util.Optional;

@Controller
public class AuthController {

    private final UtilisateurRepository utilisateurRepository;
    private final JwtService jwtService;

    public AuthController(UtilisateurRepository utilisateurRepository, JwtService jwtService) {
        this.utilisateurRepository = utilisateurRepository;
        this.jwtService = jwtService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/api/auth/login")
    @ResponseBody
    public ResponseEntity<?> authenticate(@RequestBody LoginRequest loginRequest,
                                          HttpServletResponse response) {

        Optional<Utilisateur> optUtilisateur =
                utilisateurRepository.findByUsername(loginRequest.getUsername());

        if (optUtilisateur.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Identifiants invalides"));
        }

        Utilisateur utilisateur = optUtilisateur.get();

        if (!utilisateur.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Identifiants invalides"));
        }

        String token = jwtService.generateToken(utilisateur);

        // Stocker le token dans un cookie
        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60 * 24);
        response.addCookie(cookie);

        return ResponseEntity.ok(Map.of("token", token));
    }
}