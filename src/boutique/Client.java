package boutique;

import java.util.ArrayList;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String adresse;
    private ArrayList<Commande> commandes;

    // Constructeur : le client n'a aucune commande
    public Client(int id, String nom, String prenom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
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
        System.out.println("Commandes de " + this.prenom + " " + this.nom + " :");
        for (Commande c : this.commandes) {
            System.out.println(c);
        }
    }

    
    public int getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public ArrayList<Commande> getCommandes() {
        return this.commandes;
    }

    
    @Override
    public String toString() {
        return "Client " + this.id + " : " + this.prenom + " " + this.nom + ", " + this.adresse;
    }
}
