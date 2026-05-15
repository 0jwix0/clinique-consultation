package clinique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Medecin extends Personnel {
    private int matricule;
    private String specialite;
    private final List<Consultation> consultations = new ArrayList<>();

    public Medecin(String nom, String prenom, String email, String tel, int age,
                   double salaireDeBase, int matricule, String specialite) {
        super(nom, prenom, email, tel, age, salaireDeBase);
        this.matricule = matricule;
        this.specialite = specialite;
    }

    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public void ajouterConsultation(Consultation consultation) {
        if (consultation == null) {
            throw new IllegalArgumentException("La consultation ne peut pas etre null.");
        }
        consultations.add(consultation);
    }

    public List<Consultation> getConsultations() {
        return Collections.unmodifiableList(consultations);
    }

    @Override
    public double calculerHonoraires() {
        return salaireDeBase * 1.15;
    }

    @Override
    public String toString() {
        return "Dr. " + getNomComplet() + " - " + specialite;
    }
}
