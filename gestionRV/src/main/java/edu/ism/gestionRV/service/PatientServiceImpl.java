package edu.ism.gestionRV.service;

import edu.ism.gestionRV.entity.Patient;
import edu.ism.gestionRV.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    @Override
    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> searchPatientByName(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return getAllPatients();
        }
        return patientRepository.searchPatientByName(nom);
    }
}
