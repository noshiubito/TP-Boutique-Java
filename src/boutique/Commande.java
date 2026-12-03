package boutique;

import java.util.ArrayList;

public class Commande {
    private int id;
    private int date; // format AAAAMMJJ, par exemple 20261126
    private Client client;
    private ArrayList<Produit> produits;

    // Constructeur : au début, la commande est vide
    public Commande(int id, int date, Client client) {
        this.id = id;
        this.date = date;
        this.client = client;
        this.produits = new ArrayList<Produit>();
        // La commande s'ajoute toute seule à la liste du client
        client.ajouterCommande(this);
    }

    // Ajoute un produit seulement s'il reste du stock
    // Renvoie false si le produit n'a pas été ajouté
    public boolean ajouterProduit(Produit p) {
        if (p.retirerStock(1)) {
            this.produits.add(p);
            return true;
        }
        return false;
    }

    // Enlève un produit de la commande et le remet en stock
    public void supprimerProduit(Produit p) {
        if (this.produits.remove(p)) {
            p.ajouterStock(1);
        }
    }

    // Renvoie le nombre de produits dans la commande
    public int getQuantite() {
        return this.produits.size();
    }

    // Renvoie la somme des prix HT
    public float calculerPanier() {
        float total = 0;
        for (Produit p : this.produits) {
            total = total + p.getPrixHT();
        }
        return total;
    }

    // Affiche tous les produits de la commande
    public void afficherProduits() {
        for (Produit p : this.produits) {
            System.out.println("  - " + p.getNom() + " : " + p.getPrixHT() + " €");
        }
    }

    public int getId() {
        return this.id;
    }

    public int getDate() {
        return this.date;
    }

    public Client getClient() {
        return this.client;
    }

    public ArrayList<Produit> getProduits() {
        return this.produits;
    }

    @Override
    public String toString() {
        return "Commande " + this.id + " (date " + this.date + ") : " + getQuantite()
                + " produits, total = " + calculerPanier() + " € HT";
    }
}
