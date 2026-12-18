package boutique;

// LivraisonDomicile "implements" Livraison : elle respecte le contrat,
// donc elle doit écrire getNom() et calculerFrais().
public class LivraisonDomicile implements Livraison {

    @Override
    public String getNom() {
        return "Livraison à domicile";
    }

    // 5 € de frais, gratuite si le panier HT fait 50 € ou plus
    @Override
    public float calculerFrais(Commande commande) {
        if (commande.calculerPanier() >= 50) {
            return 0;
        }
        return 5.0f;
    }
}
