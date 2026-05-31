package edu.ism.gestionRV.controller;

import edu.ism.gestionRV.entity.DemandeRendezVous;
import edu.ism.gestionRV.repository.DemandeRendezVousRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/demande-rendezvous")
public class DemandeRendezVousController {

    private final DemandeRendezVousRepository repository;

    public DemandeRendezVousController(DemandeRendezVousRepository repository) {
        this.repository = repository;
    }

    /**
     * Liste toutes les demandes de rendez-vous pour un patient donné.
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<DemandeRendezVous>> getDemandesByPatient(@PathVariable Long patientId) {
        List<DemandeRendezVous> demandes = repository.findByPatientId(patientId);
        return ResponseEntity.ok(demandes);
    }
}
