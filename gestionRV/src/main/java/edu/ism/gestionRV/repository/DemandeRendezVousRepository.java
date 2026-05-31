package edu.ism.gestionRV.repository;

import edu.ism.gestionRV.entity.DemandeRendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DemandeRendezVousRepository extends JpaRepository<DemandeRendezVous, Long> {
    List<DemandeRendezVous> findByPatientId(Long patientId);
}
