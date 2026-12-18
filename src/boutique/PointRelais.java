package boutique;

// PointRelais respecte le même contrat que LivraisonDomicile,
// mais calcule les frais autrement.
public class PointRelais implements Livraison {

    @Override
    public String getNom() {
        return "Point relais";
    }

    // Toujours 2 €, quel que soit le panier
    @Override
    public float calculerFrais(Commande commande) {
        return 2.0f;
    }
}
