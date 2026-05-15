package clinique;

import java.time.LocalDate;

public class Consultation {
    private int numeroConsultation;
    private LocalDate date;
    private double montant;
    private Medecin medecin;
    private Patient patient;

    public Consultation(int numeroConsultation, LocalDate date, double montant, Medecin medecin, Patient patient) {
        this.numeroConsultation = numeroConsultation;
        this.date = date;
        setMontant(montant);
        setMedecin(medecin);
        setPatient(patient);
    }

    public int getNumeroConsultation() {
        return numeroConsultation;
    }

    public void setNumeroConsultation(int numeroConsultation) {
        this.numeroConsultation = numeroConsultation;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("La date ne peut pas etre null.");
        }
        this.date = date;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        if (montant < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas etre negatif.");
        }
        this.montant = montant;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        if (medecin == null) {
            throw new IllegalArgumentException("Le medecin ne peut pas etre null.");
        }
        this.medecin = medecin;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Le patient ne peut pas etre null.");
        }
        this.patient = patient;
    }

    @Override
    public String toString() {
        return "Consultation n°" + numeroConsultation +
                " | date=" + date +
                " | montant=" + montant +
                " DH | medecin=" + medecin.getNomComplet() +
                " | patient=" + patient.getNomComplet();
    }
}
