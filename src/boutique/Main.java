package boutique;

import java.sql.SQLException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Création du client et des produits
        Client c1 = new Client(1, "Dupont", "Jean", "12 rue de Paris");
        Produit p1 = new Produit(1, "Clavier", 25.0f, 10);
        Produit p2 = new Produit(2, "Souris", 15.0f, 2);
        System.out.println(c1);
        System.out.println(p1);
        System.out.println(p2);

        // Création d'une commande avec des produits
        System.out.println();
        Commande cmd = new Commande(1, 20261126, c1);
        cmd.ajouterProduit(p1);
        cmd.ajouterProduit(p2);
        cmd.ajouterProduit(p2);
        c1.afficherCommandes();
        cmd.afficherProduits();

        // Test : il n'y a plus de souris en stock
        System.out.println();
        System.out.println("Souris disponible ? " + p2.estDisponible());
        if (cmd.ajouterProduit(p2)) {
            System.out.println("Souris ajoutée");
        } else {
            System.out.println("Pas assez de stock pour la souris");
        }

        // Test : on enlève une souris, elle revient en stock
        System.out.println();
        cmd.supprimerProduit(p2);
        System.out.println("Après suppression d'une souris :");
        System.out.println(cmd);
        System.out.println(p2);

        // Test : prix avec la TVA
        System.out.println();
        System.out.println("Prix TTC du clavier : " + p1.prixTTC() + " €");

        // Test : on enlève la commande du client
        System.out.println();
        System.out.println("Nombre de commandes : " + c1.nombreCommandes());
        c1.supprimerCommande(cmd);
        System.out.println("Après suppression : " + c1.nombreCommandes());

        testHeritage();
        testInterface();
        testBaseDeDonnees();
    }

    // ===== PARTIE 2 : HÉRITAGE =====
    public static void testHeritage() {
        System.out.println();
        System.out.println("===== HÉRITAGE =====");

        // Un ProduitAlimentaire EST un Produit : on peut le mettre dans une variable Produit
        Produit clavier = new Produit(10, "Clavier", 25.0f, 5);
        Produit pain = new ProduitAlimentaire(11, "Pain", 1.0f, 30, 20261220);

        // Même méthode prixTTC(), mais résultat différent (20 % ou 5,5 % de TVA)
        System.out.println(clavier.getNom() + " : " + clavier.prixTTC() + " € TTC (TVA 20 %)");
        System.out.println(pain.getNom() + " : " + pain.prixTTC() + " € TTC (TVA 5,5 %)");

        // Client hérite de Personne : getNomComplet() vient de Personne
        Client c = new Client(10, "Durand", "Paul", "3 place Bellecour");
        System.out.println("Nom complet (méthode de Personne) : " + c.getNomComplet());
    }

    // ===== PARTIE 3 : INTERFACE =====
    public static void testInterface() {
        System.out.println();
        System.out.println("===== INTERFACE =====");

        // Une commande avec un clavier à 25 €
        Client c = new Client(20, "Petit", "Marie", "8 rue Victor Hugo");
        Commande cmd = new Commande(20, 20261218, c);
        cmd.ajouterProduit(new Produit(20, "Clavier", 25.0f, 5));

        // Deux variables de type Livraison (l'interface), mais deux classes différentes
        Livraison domicile = new LivraisonDomicile();
        Livraison relais = new PointRelais();

        // Même méthode calculerFrais(), mais résultat différent
        System.out.println("Panier : " + cmd.calculerPanier() + " € HT");
        System.out.println(domicile.getNom() + " : " + domicile.calculerFrais(cmd) + " € de frais");
        System.out.println(relais.getNom() + " : " + relais.calculerFrais(cmd) + " € de frais");

        // On choisit le point relais : total = panier + frais
        cmd.choisirLivraison(relais);
        System.out.println("Total avec " + cmd.getLivraison().getNom() + " : " + cmd.calculerTotal() + " € HT");
    }

    // BASE DE DONNÉES (Docker)
    public static void testBaseDeDonnees() {
        System.out.println();
        System.out.println("BASE DE DONNÉES ");
        try {
            // 1) Lire les clients
            ArrayList<Client> clients = BaseDeDonnees.listerClients();
            System.out.println("Clients dans la base :");
            for (Client c : clients) {
                System.out.println("  " + c);
            }

            // 2) Lire les produits (certains sont des ProduitAlimentaire)
            ArrayList<Produit> produits = BaseDeDonnees.listerProduits();
            System.out.println("Produits dans la base :");
            for (Produit p : produits) {
                System.out.println("  " + p + " -> " + p.prixTTC() + " € TTC");
            }

            // 3) Créer une commande et l'enregistrer dans la base
            Client client = clients.get(0);
            int id = BaseDeDonnees.prochainIdCommande();
            Commande cmd = new Commande(id, 20261217, client);
            cmd.ajouterProduit(produits.get(0)); // Clavier
            cmd.ajouterProduit(produits.get(2)); // Chocolat
            BaseDeDonnees.enregistrerCommande(cmd);
            System.out.println("Commande enregistrée : " + cmd);
            System.out.println(client.getNomComplet() + " a maintenant "
                    + BaseDeDonnees.compterCommandes(client) + " commande(s) dans la base");

        } catch (SQLException e) {
            System.out.println("Erreur avec la base de données : " + e.getMessage());
            System.out.println("-> Vérifie que Docker est lancé : docker compose up -d");
        }
    }
}
