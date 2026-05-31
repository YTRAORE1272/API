package edu.ism.gestionRV.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, updatable = false, nullable = false)
    private String numero;

    private String nom;
    private String adresse;
    private String telephone;

    @Column(columnDefinition = "TEXT")
    private String antecedents;

    @Column(name = "created_at")
    private LocalDate createAt;

    /**
     * Initialise la date de création si elle est absente (gestion du passif
     * historique).
     */
    @PrePersist
    public void prePersist() {
        if (this.createAt == null) {
            this.createAt = LocalDate.now();
        }
    }
}
