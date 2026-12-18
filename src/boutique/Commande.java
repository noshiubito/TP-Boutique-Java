package boutique;

import java.util.ArrayList;

public class Commande {
    private int id;
    private int date; // format AAAAMMJJ, par exemple 20261126
    private Client client;
    private ArrayList<Produit> produits;
    private Livraison livraison; // le type est l'INTERFACE ; null si rien n'est choisi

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

    // Choisit la livraison : accepte tout objet qui "implements Livraison"
    public void choisirLivraison(Livraison l) {
        this.livraison = l;
    }

    // Renvoie le panier + les frais de port (si une livraison est choisie)
    public float calculerTotal() {
        if (this.livraison == null) {
            return calculerPanier(); // pas de livraison, pas de frais
        }
        // "this" = cette commande, pour que la livraison calcule ses frais
        return calculerPanier() + this.livraison.calculerFrais(this);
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

    public Livraison getLivraison() {
        return this.livraison;
    }

    @Override
    public String toString() {
        return "Commande " + this.id + " (date " + this.date + ") : " + getQuantite()
                + " produits, total = " + calculerPanier() + " € HT";
    }
}
