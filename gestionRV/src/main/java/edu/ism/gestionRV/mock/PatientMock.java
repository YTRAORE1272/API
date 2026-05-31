package edu.ism.gestionRV.mock;

import edu.ism.gestionRV.entity.Patient;
import edu.ism.gestionRV.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PatientMock implements CommandLineRunner {

    private final PatientRepository patientRepository;

    public PatientMock(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void run(String... args) {
        if (patientRepository.count() == 0) {
            patientRepository.save(Patient.builder()
                    .numero("PAT-001")
                    .nom("Dupont Jean")
                    .adresse("12 rue de Paris, 75001 Paris")
                    .telephone("0601020304")
                    .antecedents("Hypertension, diabète")
                    .build());
            patientRepository.save(Patient.builder()
                    .numero("PAT-002")
                    .nom("Martin Claire")
                    .adresse("8 avenue Victor Hugo, 69002 Lyon")
                    .telephone("0611223344")
                    .antecedents("Asthme")
                    .build());
            patientRepository.save(Patient.builder()
                    .numero("PAT-003")
                    .nom("Nguyen Paul")
                    .adresse("5 rue des Lilas, 31000 Toulouse")
                    .telephone("0622334455")
                    .antecedents("Aucun")
                    .build());
        }
    }
}
