package boutique;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ClientTest {

    // HÉRITAGE : un Client EST une Personne
    @Test
    public void unClientEstUnePersonne() {
        Client client = new Client(1, "Dupont", "Jean", "12 rue de Paris");
        assertTrue(client instanceof Personne);
    }

    // HÉRITAGE : getNomComplet() est écrite dans Personne, pas dans Client
    @Test
    public void getNomCompletVientDePersonne() {
        Client client = new Client(1, "Dupont", "Jean", "12 rue de Paris");
        assertEquals("Jean Dupont", client.getNomComplet());
    }

    @Test
    public void laCommandeSAjouteAuClient() {
        Client client = new Client(1, "Dupont", "Jean", "12 rue de Paris");
        new Commande(1, 20261218, client);
        assertEquals(1, client.nombreCommandes());
    }
}
