package boutique;

// HÉRITAGE : ProduitAlimentaire "extends" Produit.
// Un produit alimentaire est un produit comme les autres (nom, prix, stock...)
// mais il a en plus une date limite, et une TVA de 5,5 % au lieu de 20 %.
public class ProduitAlimentaire extends Produit {
    private int dateLimite; // format AAAAMMJJ, par exemple 20270115

    public ProduitAlimentaire(int id, String nom, float prixHT, int stock, int dateLimite) {
        super(id, nom, prixHT, stock); // appelle le constructeur de Produit
        this.dateLimite = dateLimite;
    }

    // REDÉFINITION (@Override) : on remplace la méthode de la classe mère.
    // prixTTC() de Produit appellera automatiquement cette version.
    @Override
    public float getTauxTVA() {
        return 0.055f;
    }

    // Renvoie true si la date limite est passée
    public boolean estPerime(int dateDuJour) {
        return dateDuJour > this.dateLimite;
    }

    public int getDateLimite() {
        return this.dateLimite;
    }

    @Override
    public String toString() {
        return super.toString() + ", à consommer avant le " + this.dateLimite;
    }
}
