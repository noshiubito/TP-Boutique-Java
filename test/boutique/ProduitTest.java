package boutique;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

// TEST UNITAIRE : chaque méthode @Test vérifie une seule chose.
// assertEquals(valeur attendue, valeur obtenue)
// Pour les float, on ajoute une marge d'erreur : 0.001f
public class ProduitTest {

    @Test
    public void prixTTCProduitNormal() {
        Produit clavier = new Produit(1, "Clavier", 25.0f, 10);
        assertEquals(30.0f, clavier.prixTTC(), 0.001f); // TVA 20 %
    }

    // HÉRITAGE : même méthode prixTTC(), mais la TVA est redéfinie
    @Test
    public void prixTTCProduitAlimentaire() {
        Produit pates = new ProduitAlimentaire(2, "Pâtes", 10.0f, 10, 20270101);
        assertEquals(10.55f, pates.prixTTC(), 0.001f); // TVA 5,5 %
    }

    @Test
    public void retirerStockDiminueLeStock() {
        Produit clavier = new Produit(1, "Clavier", 25.0f, 10);
        clavier.retirerStock(3);
        assertEquals(7, clavier.getStock());
    }

    @Test
    public void retirerStockRefuseSiPasAssez() {
        Produit souris = new Produit(2, "Souris", 15.0f, 2);
        assertFalse(souris.retirerStock(3));
    }
}
