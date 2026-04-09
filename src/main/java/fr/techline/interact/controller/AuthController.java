package fr.techline.interact.controller;

import fr.techline.interact.controller.dto.LoginRequest;
import fr.techline.interact.domain.Utilisateur;
import fr.techline.interact.repository.UtilisateurRepository;
import fr.techline.interact.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Import ajouté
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
    private final BCryptPasswordEncoder passwordEncoder; // Ajouté

    // Constructeur mis à jour pour injecter le passwordEncoder
    public AuthController(UtilisateurRepository utilisateurRepository,
                          JwtService jwtService,
                          BCryptPasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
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

        // 1. On vérifie si l'utilisateur existe
        if (optUtilisateur.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Identifiants invalides"));
        }

        Utilisateur utilisateur = optUtilisateur.get();

        // 2. ✅ REMPLACEMENT CRUCIAL : On utilise .matches()
        // loginRequest.getPassword() est le mot de passe en CLAIR envoyé par l'utilisateur
        // utilisateur.getPassword() est le HASH stocké en base de données
        if (!passwordEncoder.matches(loginRequest.getPassword(), utilisateur.getPassword())) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Identifiants invalides"));
        }

        // 3. Si c'est bon, on génère le token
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