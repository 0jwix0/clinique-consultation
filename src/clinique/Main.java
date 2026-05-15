package clinique;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CliniqueService clinique = new CliniqueService();

        Patient patient1 = new Patient("Amrani", "Salma", "salma@example.com", "0600000001", 28);
        Patient patient2 = new Patient("Benali", "Omar", "omar@example.com", "0600000002", 35);

        Medecin medecin1 = new Medecin("Bousselham", "Youssef", "y.bousselham@clinique.ma", "0522000001", 45, 12000, 101, "Cardiologie");
        Medecin medecin2 = new Medecin("Naciri", "Hind", "h.naciri@clinique.ma", "0522000002", 39, 11000, 102, "Dermatologie");

        clinique.ajouterPatient(patient1);
        clinique.ajouterPatient(patient2);

        clinique.planifierConsultation("salma@example.com", medecin1, LocalDate.of(2025, 3, 15), 300);
        clinique.planifierConsultation("omar@example.com", medecin1, LocalDate.of(2025, 3, 15), 250);
        clinique.planifierConsultation("salma@example.com", medecin2, LocalDate.of(2025, 3, 16), 200);

        System.out.println("Toutes les consultations :");
        clinique.getConsultations().forEach(System.out::println);

        System.out.println("\nConsultations du 15/03/2025 :");
        clinique.filtrerConsultationsParDate(LocalDate.of(2025, 3, 15)).forEach(System.out::println);

        System.out.println("\nConsultations du medecin Bousselham :");
        clinique.listerConsultationsParMedecin("Bousselham").forEach(System.out::println);

        System.out.println("\nHonoraires de " + medecin1.getNomComplet() + " : " + medecin1.calculerHonoraires() + " DH");
    }
}
