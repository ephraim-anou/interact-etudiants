package fr.techline.interact;

import fr.techline.interact.domain.Role;
import fr.techline.interact.domain.Utilisateur;
import fr.techline.interact.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InterActApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterActApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UtilisateurRepository repo) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                repo.save(new Utilisateur("admin", "admin@techline.fr", "P@assvv0rd", Role.ADMIN));
                System.out.println("Utilisateur admin cree !");
            } else {
                System.out.println("Utilisateur admin deja existant.");
            }
            if (repo.findByUsername("tech").isEmpty()) {
                repo.save(new Utilisateur("tech", "tech@techline.fr", "P@assvv0rd", Role.TECH));
                System.out.println("Utilisateur tech cree !");
            } else {
                System.out.println("Utilisateur tech deja existant.");
            }
        };
    }
}