package fr.techline.interact.config;

import fr.techline.interact.domain.Role;
import fr.techline.interact.domain.Utilisateur;
import fr.techline.interact.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(UtilisateurRepository repo, BCryptPasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                if (repo.findByUsername("admin").isEmpty()) {
                    repo.save(new Utilisateur("admin", "admin@techline.fr", encoder.encode("admin"), Role.ADMIN));
                    System.out.println("Utilisateur admin créé avec mot de passe haché !");
                }
                if (repo.findByUsername("tech").isEmpty()) {
                    repo.save(new Utilisateur("tech", "tech@techline.fr", encoder.encode("tech"), Role.TECH));
                    System.out.println("Utilisateur tech créé avec mot de passe haché !");
                }
            }
        };
    }
}