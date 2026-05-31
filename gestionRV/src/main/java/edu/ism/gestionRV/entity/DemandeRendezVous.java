package edu.ism.gestionRV.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DemandeRendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String motif;

    private LocalDate dateDemande;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
}
