package clinique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patient extends Personne {
    private final List<Consultation> historiqueConsultations = new ArrayList<>();

    public Patient(String nom, String prenom, String email, String tel, int age) {
        super(nom, prenom, email, tel, age);
    }

    public void ajouterConsultation(Consultation consultation) {
        if (consultation == null) {
            throw new IllegalArgumentException("La consultation ne peut pas etre null.");
        }
        historiqueConsultations.add(consultation);
    }

    public List<Consultation> getHistoriqueConsultations() {
        return Collections.unmodifiableList(historiqueConsultations);
    }

    @Override
    public String toString() {
        return "Patient{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", tel='" + tel + '\'' +
                ", age=" + age +
                '}';
    }
}
