package edu.ism.gestionRV.service;

import edu.ism.gestionRV.entity.Patient;
import java.util.List;
import java.util.Optional;

public interface PatientService {
    List<Patient> getAllPatients();

    Optional<Patient> getPatientById(Long id);

    Patient addPatient(Patient patient);

    List<Patient> searchPatientByName(String nom);
}
