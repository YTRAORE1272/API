package edu.ism.gestionRV.controller;

import edu.ism.gestionRV.entity.Patient;
import edu.ism.gestionRV.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    /**
     * Liste tous les patients, avec filtre optionnel par nom.
     */
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients(@RequestParam(defaultValue = "") String nom) {
        List<Patient> patients = patientService.searchPatientByName(nom);
        return ResponseEntity.ok(patients);
    }

    /**
     * Récupère un patient par son ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id).orElse(null));
    }

    /**
     * Crée un nouveau patient.
     */
    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient) {
        Patient saved = patientService.addPatient(patient);
        return ResponseEntity.ok(saved);
    }
}
