package clinique;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CliniqueService {
    private final List<Consultation> consultations = new ArrayList<>();
    private final Map<String, Patient> patientsParEmail = new HashMap<>();
    private int prochainNumeroConsultation = 1;

    public void ajouterPatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Le patient ne peut pas etre null.");
        }
        patientsParEmail.put(patient.getEmail(), patient);
    }

    public Patient rechercherPatientParEmail(String email) {
        return patientsParEmail.get(email);
    }

    public Consultation planifierConsultation(String emailPatient, Medecin medecin, LocalDate date, double montant) {
        Patient patient = rechercherPatientParEmail(emailPatient);

        if (patient == null) {
            throw new IllegalArgumentException("Patient introuvable avec l'email : " + emailPatient);
        }

        Consultation consultation = new Consultation(
                prochainNumeroConsultation++,
                date,
                montant,
                medecin,
                patient
        );

        consultations.add(consultation);
        patient.ajouterConsultation(consultation);
        medecin.ajouterConsultation(consultation);

        return consultation;
    }

    public List<Consultation> getConsultations() {
        return new ArrayList<>(consultations);
    }

    public List<Consultation> filtrerConsultationsParDate(LocalDate date) {
        return consultations.stream()
                .filter(c -> c.getDate().equals(date))
                .collect(Collectors.toList());
    }

    public List<Consultation> listerConsultationsParMedecin(String nomMedecin) {
        return consultations.stream()
                .filter(c -> c.getMedecin().getNom().equalsIgnoreCase(nomMedecin))
                .collect(Collectors.toList());
    }
}
