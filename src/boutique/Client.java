package boutique;

import java.util.ArrayList;

// HÉRITAGE : Client "extends" Personne.
// Client récupère automatiquement id, nom, prenom et leurs getters,
// et ajoute ce qui est propre à un client : l'adresse et les commandes.
public class Client extends Personne {
    private String adresse;
    private ArrayList<Commande> commandes;

    // Constructeur : le client n'a aucune commande
    public Client(int id, String nom, String prenom, String adresse) {
        super(id, nom, prenom); // appelle le constructeur de Personne
        this.adresse = adresse;
        this.commandes = new ArrayList<Commande>();
    }

    // Ajoute une commande à la liste du client
    public void ajouterCommande(Commande c) {
        this.commandes.add(c);
    }

    // Enlève une commande de la liste du client
    public void supprimerCommande(Commande c) {
        this.commandes.remove(c);
    }

    // Renvoie le nombre de commandes du client
    public int nombreCommandes() {
        return this.commandes.size();
    }

    // Affiche toutes les commandes du client
    public void afficherCommandes() {
        System.out.println("Commandes de " + getNomComplet() + " :");
        for (Commande c : this.commandes) {
            System.out.println(c);
        }
    }

    public String getAdresse() {
        return this.adresse;
    }

    public ArrayList<Commande> getCommandes() {
        return this.commandes;
    }

    // On réutilise le toString() de Personne avec super.toString()
    @Override
    public String toString() {
        return "Client " + super.toString() + ", " + this.adresse;
    }
}
