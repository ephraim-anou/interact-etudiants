package fr.techline.interact.repository;

import fr.techline.interact.domain.Intervention;
import fr.techline.interact.domain.StatutIntervention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterventionRepository extends JpaRepository<Intervention, Long> {

    // Partie 8 : filtre par statut (Spring Data génère la requête automatiquement)
    List<Intervention> findByStatut(StatutIntervention statut);
}