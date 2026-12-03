package boutique;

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
    }
}
