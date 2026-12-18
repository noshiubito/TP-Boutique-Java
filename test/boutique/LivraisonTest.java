package boutique;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LivraisonTest {
    private Produit clavier;
    private Commande commande;

    // Lancée avant chaque test : une commande avec un clavier à 25 €
    @BeforeEach
    public void preparer() {
        Client client = new Client(1, "Dupont", "Jean", "12 rue de Paris");
        clavier = new Produit(1, "Clavier", 25.0f, 10);
        commande = new Commande(1, 20261218, client);
        commande.ajouterProduit(clavier);
    }

    @Test
    public void domicileCoute5Euros() {
        Livraison livraison = new LivraisonDomicile();
        assertEquals(5.0f, livraison.calculerFrais(commande), 0.001f);
    }

    @Test
    public void domicileGratuitAPartirDe50Euros() {
        commande.ajouterProduit(clavier); // le panier fait maintenant 50 €
        Livraison livraison = new LivraisonDomicile();
        assertEquals(0.0f, livraison.calculerFrais(commande), 0.001f);
    }

    @Test
    public void pointRelaisCoute2Euros() {
        Livraison livraison = new PointRelais();
        assertEquals(2.0f, livraison.calculerFrais(commande), 0.001f);
    }
}
