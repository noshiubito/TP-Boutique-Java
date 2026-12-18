package boutique;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandeTest {
    private Produit clavier;
    private Produit souris;
    private Commande commande;

    // @BeforeEach : cette méthode est lancée AVANT chaque test,
    // donc chaque test commence avec des objets tout neufs
    @BeforeEach
    public void preparer() {
        Client client = new Client(1, "Dupont", "Jean", "12 rue de Paris");
        clavier = new Produit(1, "Clavier", 25.0f, 10);
        souris = new Produit(2, "Souris", 15.0f, 1); // une seule en stock
        commande = new Commande(1, 20261218, client);
    }

    @Test
    public void calculerPanier() {
        commande.ajouterProduit(clavier);
        commande.ajouterProduit(souris);
        assertEquals(40.0f, commande.calculerPanier(), 0.001f); // 25 + 15
    }

    @Test
    public void ajouterProduitRefuseSansStock() {
        commande.ajouterProduit(souris);
        assertFalse(commande.ajouterProduit(souris)); // il n'y en a plus
    }

    @Test
    public void supprimerProduitRemetEnStock() {
        commande.ajouterProduit(souris);
        commande.supprimerProduit(souris);
        assertEquals(1, souris.getStock());
    }

    @Test
    public void supprimerProduitEnleveDeLaCommande() {
        commande.ajouterProduit(souris);
        commande.supprimerProduit(souris);
        assertEquals(0, commande.getQuantite());
    }

    @Test
    public void calculerTotalSansLivraison() {
        commande.ajouterProduit(clavier);
        assertEquals(25.0f, commande.calculerTotal(), 0.001f);
    }

    @Test
    public void calculerTotalAvecPointRelais() {
        commande.ajouterProduit(clavier);
        commande.choisirLivraison(new PointRelais());
        assertEquals(27.0f, commande.calculerTotal(), 0.001f); // 25 + 2
    }
}
