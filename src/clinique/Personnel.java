package clinique;

public abstract class Personnel extends Personne {
    protected double salaireDeBase;

    public Personnel(String nom, String prenom, String email, String tel, int age, double salaireDeBase) {
        super(nom, prenom, email, tel, age);
        setSalaireDeBase(salaireDeBase);
    }

    public double getSalaireDeBase() {
        return salaireDeBase;
    }

    public void setSalaireDeBase(double salaireDeBase) {
        if (salaireDeBase < 0) {
            throw new IllegalArgumentException("Le salaire de base ne peut pas etre negatif.");
        }
        this.salaireDeBase = salaireDeBase;
    }

    public abstract double calculerHonoraires();
}
