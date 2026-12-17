package boutique;

// Classe MÈRE (classe parente).
// "abstract" veut dire qu'on ne peut pas faire "new Personne(...)" directement :
// on crée seulement des classes filles, comme Client.
public abstract class Personne {
    private int id;
    private String nom;
    private String prenom;

    // Constructeur : il est appelé par les classes filles avec super(...)
    public Personne(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    public int getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    // Méthode héritée par toutes les classes filles
    public String getNomComplet() {
        return this.prenom + " " + this.nom;
    }

    @Override
    public String toString() {
        return this.id + " : " + getNomComplet();
    }
}
