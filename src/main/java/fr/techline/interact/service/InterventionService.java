package fr.techline.interact.service;

import fr.techline.interact.domain.Intervention;
import fr.techline.interact.domain.StatutIntervention;
import fr.techline.interact.repository.InterventionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InterventionService {

    private final InterventionRepository interventionRepository;

    public InterventionService(InterventionRepository interventionRepository) {
        this.interventionRepository = interventionRepository;
    }

    public List<Intervention> getAll() {
        return interventionRepository.findAll();
    }

    public Optional<Intervention> getById(Long id) {
        return interventionRepository.findById(id);
    }

    public Intervention save(Intervention intervention) {
        if (intervention.getId() == null) {
            intervention.setStatut(StatutIntervention.PLANIFIEE);
        }
        return interventionRepository.save(intervention);
    }

    public void delete(Long id) {
        interventionRepository.deleteById(id);
    }

    public List<Intervention> getByStatut(StatutIntervention statut) {
        return interventionRepository.findByStatut(statut);
    }
}