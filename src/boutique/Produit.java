package boutique;

public class Produit {
    // Attributs
    private int id;
    private String nom;
    private float prixHT;
    private int stock;

    // Constructeur
    public Produit(int id, String nom, float prixHT, int stock) {
        this.id = id;
        this.nom = nom;
        this.prixHT = prixHT;
        this.stock = stock;
    }

    // Ajoute une quantité au stock
    public void ajouterStock(int quantite) {
        this.stock = this.stock + quantite;
    }

    // Enlève une quantité du stock
    // Renvoie false s'il n'y a pas assez de stock
    public boolean retirerStock(int quantite) {
        if (quantite > this.stock) {
            return false;
        }
        this.stock = this.stock - quantite;
        return true;
    }

    // Renvoie true s'il reste au moins un produit
    public boolean estDisponible() {
        return this.stock > 0;
    }

    // Taux de TVA d'un produit normal : 20 %
    // Les classes filles (ex : ProduitAlimentaire) peuvent changer ce taux
    public float getTauxTVA() {
        return 0.20f;
    }

    // Prix avec la TVA, arrondi à 2 chiffres après la virgule
    // getTauxTVA() donne 20 % pour un Produit et 5,5 % pour un ProduitAlimentaire
    public float prixTTC() {
        float prix = this.prixHT * (1 + getTauxTVA());
        return Math.round(prix * 100) / 100f;
    }
    
    public int getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public float getPrixHT() {
        return this.prixHT;
    }

    public int getStock() {
        return this.stock;
    }

    // Texte affiché quand on fait System.out.println(produit)
    @Override
    public String toString() {
        return "Produit " + this.id + " : " + this.nom + ", " + this.prixHT + " € HT, stock = " + this.stock;
    }
}
