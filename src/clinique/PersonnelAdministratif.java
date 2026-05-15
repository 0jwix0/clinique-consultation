package clinique;

public class PersonnelAdministratif extends Personne {
    private String poste;

    public PersonnelAdministratif(String nom, String prenom, String email, String tel, int age, String poste) {
        super(nom, prenom, email, tel, age);
        this.poste = poste;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    @Override
    public String toString() {
        return getNomComplet() + " - " + poste;
    }
}
