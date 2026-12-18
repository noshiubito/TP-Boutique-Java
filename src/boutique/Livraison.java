package boutique;

// INTERFACE : c'est un contrat.
// Elle dit CE QUE une livraison doit savoir faire, mais pas COMMENT.
// Chaque classe qui "implements Livraison" doit écrire ces deux méthodes.
public interface Livraison {

    // Renvoie le nom du mode de livraison
    String getNom();

    // Renvoie les frais de port (HT) pour une commande
    float calculerFrais(Commande commande);
}
