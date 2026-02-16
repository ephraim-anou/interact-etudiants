package fr.techline.interact.service;

import fr.techline.interact.domain.Technicien;
import fr.techline.interact.repository.TechnicienRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TechnicienService {

    private final TechnicienRepository technicienRepository;

    public TechnicienService(TechnicienRepository technicienRepository) {
        this.technicienRepository = technicienRepository;
    }

    // C'est cette méthode qu'il te manque !
    public List<Technicien> getAll() {
        return technicienRepository.findAll();
    }

    // Ajoute aussi celles-ci pour être tranquille pour la suite
    public void save(Technicien technicien) {
        technicienRepository.save(technicien);
    }

    public void delete(Long id) {
        technicienRepository.deleteById(id);
    }
}