package fr.techline.interact.repository;

import fr.techline.interact.domain.Intervention;
import fr.techline.interact.domain.StatutIntervention;
import fr.techline.interact.repository.InterventionRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Repository
public interface InterventionRepository extends JPa{


    List<Intervention> findAll();

    Optional<Intervention> findById(Long id);

    Intervention save(Intervention intervention);

    void deleteById(Long id);
}