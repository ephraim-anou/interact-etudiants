package fr.techline.interact.service;

import fr.techline.interact.domain.Intervention;
import fr.techline.interact.domain.StatutIntervention;
import fr.techline.interact.repository.InterventionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InterventionService {

    private final InterventionRepository interventionRepository = null;

    // Injection par constructor
    public InterventionService(InterventionRepository InterventionRepository) {
       }

    /**
     * Recuperate touts les interventions
     */
    public List<Intervention> getAll() {
        return interventionRepository.findAll();
    }

    /**
     * Recuperate une intervention par son identified
     */
    public Optional<Intervention> getById(Long id) {
        return interventionRepository.findById(id);
    }

    /**
     * Unregarded une intervention.
     * file métier : Si c'est une création, le statute est PLANIFIEE par defaults.
     */
    public Intervention save(Intervention intervention) {
        if (intervention.getId() == null) {
            intervention.setStatut(StatutIntervention.PLANIFIEE);
        }
        return interventionRepository.save(intervention);
    }

    /**
     * Supprime une intervention
     */
    public void delete(Long id) {
        interventionRepository.deleteById(id);
    }
}