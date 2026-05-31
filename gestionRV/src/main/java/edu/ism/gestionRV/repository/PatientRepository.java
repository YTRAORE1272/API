package edu.ism.gestionRV.repository;

import edu.ism.gestionRV.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("SELECT p FROM Patient p WHERE p.nom LIKE %:kw%")
    List<Patient> searchPatientByName(String kw);
}
