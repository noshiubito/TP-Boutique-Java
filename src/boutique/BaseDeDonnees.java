package boutique;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// Cette classe fait le lien entre le programme Java et la base MySQL (dans Docker).
// Elle utilise JDBC : la façon standard de parler à une base de données en Java.
public class BaseDeDonnees {

    // Infos de connexion : les mêmes que dans docker-compose.yml
    private static final String URL = "jdbc:mysql://localhost:3306/boutique"
            + "?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String UTILISATEUR = "boutique";
    private static final String MOT_DE_PASSE = "boutique123";

    // Ouvre une connexion à la base
    public static Connection getConnexion() throws SQLException {
        return DriverManager.getConnection(URL, UTILISATEUR, MOT_DE_PASSE);
    }

    // ---------- CLIENTS ----------

    // Lit tous les clients de la table "client"
    public static ArrayList<Client> listerClients() throws SQLException {
        ArrayList<Client> clients = new ArrayList<Client>();
        String sql = "SELECT id, nom, prenom, adresse FROM client";

        // "try (...)" ferme automatiquement la connexion à la fin
        try (Connection connexion = getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet resultat = requete.executeQuery()) {

            // On parcourt les lignes une par une
            while (resultat.next()) {
                Client c = new Client(
                        resultat.getInt("id"),
                        resultat.getString("nom"),
                        resultat.getString("prenom"),
                        resultat.getString("adresse"));
                clients.add(c);
            }
        }
        return clients;
    }

    // Ajoute un client dans la table "client"
    public static void ajouterClient(Client c) throws SQLException {
        String sql = "INSERT INTO client (id, nom, prenom, adresse) VALUES (?, ?, ?, ?)";
        try (Connection connexion = getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql)) {
            // Chaque ? est remplacé par une valeur (1 = premier ?, 2 = deuxième ?...)
            requete.setInt(1, c.getId());
            requete.setString(2, c.getNom());
            requete.setString(3, c.getPrenom());
            requete.setString(4, c.getAdresse());
            requete.executeUpdate();
        }
    }

    // ---------- PRODUITS ----------

    // Lit tous les produits.
    // Selon la colonne "type", on crée un Produit OU un ProduitAlimentaire :
    // les deux rentrent dans la même liste grâce à l'héritage.
    public static ArrayList<Produit> listerProduits() throws SQLException {
        ArrayList<Produit> produits = new ArrayList<Produit>();
        String sql = "SELECT id, nom, prix_ht, stock, type, date_limite FROM produit";

        try (Connection connexion = getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet resultat = requete.executeQuery()) {

            while (resultat.next()) {
                int id = resultat.getInt("id");
                String nom = resultat.getString("nom");
                float prixHT = resultat.getFloat("prix_ht");
                int stock = resultat.getInt("stock");
                String type = resultat.getString("type");

                if (type.equals("ALIMENTAIRE")) {
                    int dateLimite = resultat.getInt("date_limite");
                    produits.add(new ProduitAlimentaire(id, nom, prixHT, stock, dateLimite));
                } else {
                    produits.add(new Produit(id, nom, prixHT, stock));
                }
            }
        }
        return produits;
    }

    // Met à jour le stock d'un produit dans la base
    public static void mettreAJourStock(Produit p) throws SQLException {
        String sql = "UPDATE produit SET stock = ? WHERE id = ?";
        try (Connection connexion = getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql)) {
            requete.setInt(1, p.getStock());
            requete.setInt(2, p.getId());
            requete.executeUpdate();
        }
    }

    // ---------- COMMANDES ----------

    // Donne le prochain numéro de commande libre (le plus grand + 1)
    public static int prochainIdCommande() throws SQLException {
        String sql = "SELECT MAX(id) AS maxi FROM commande";
        try (Connection connexion = getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet resultat = requete.executeQuery()) {
            resultat.next();
            return resultat.getInt("maxi") + 1; // MAX vaut 0 si la table est vide
        }
    }

    // Enregistre une commande, ses produits, et met à jour les stocks
    public static void enregistrerCommande(Commande cmd) throws SQLException {
        String sqlCommande = "INSERT INTO commande (id, date, client_id) VALUES (?, ?, ?)";
        String sqlLigne = "INSERT INTO commande_produit (commande_id, produit_id) VALUES (?, ?)";

        try (Connection connexion = getConnexion()) {
            // 1) la commande
            try (PreparedStatement requete = connexion.prepareStatement(sqlCommande)) {
                requete.setInt(1, cmd.getId());
                requete.setInt(2, cmd.getDate());
                requete.setInt(3, cmd.getClient().getId());
                requete.executeUpdate();
            }
            // 2) une ligne par produit
            try (PreparedStatement requete = connexion.prepareStatement(sqlLigne)) {
                for (Produit p : cmd.getProduits()) {
                    requete.setInt(1, cmd.getId());
                    requete.setInt(2, p.getId());
                    requete.executeUpdate();
                }
            }
        }
        // 3) les nouveaux stocks
        for (Produit p : cmd.getProduits()) {
            mettreAJourStock(p);
        }
    }

    // Compte le nombre de commandes enregistrées pour un client
    public static int compterCommandes(Client c) throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM commande WHERE client_id = ?";
        try (Connection connexion = getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql)) {
            requete.setInt(1, c.getId());
            try (ResultSet resultat = requete.executeQuery()) {
                resultat.next();
                return resultat.getInt("total");
            }
        }
    }
}
