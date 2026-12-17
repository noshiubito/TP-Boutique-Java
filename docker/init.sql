-- Script exécuté automatiquement par Docker au PREMIER démarrage de MySQL
SET NAMES utf8mb4;
USE boutique;

-- Table des clients (Client hérite de Personne : id, nom, prenom + adresse)
CREATE TABLE client (
    id      INT PRIMARY KEY,
    nom     VARCHAR(50)  NOT NULL,
    prenom  VARCHAR(50)  NOT NULL,
    adresse VARCHAR(100) NOT NULL
);

-- Table des produits
-- La colonne "type" dit si c'est un Produit normal ou un ProduitAlimentaire
-- date_limite est remplie seulement pour les produits alimentaires (sinon NULL)
CREATE TABLE produit (
    id          INT PRIMARY KEY,
    nom         VARCHAR(50) NOT NULL,
    prix_ht     FLOAT       NOT NULL,
    stock       INT         NOT NULL,
    type        VARCHAR(20) NOT NULL DEFAULT 'NORMAL',
    date_limite INT         NULL
);

-- Table des commandes : une commande appartient à un client
CREATE TABLE commande (
    id        INT PRIMARY KEY,
    date      INT NOT NULL,
    client_id INT NOT NULL,
    FOREIGN KEY (client_id) REFERENCES client(id)
);

-- Lien entre commandes et produits (une ligne = un produit dans une commande)
CREATE TABLE commande_produit (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    commande_id INT NOT NULL,
    produit_id  INT NOT NULL,
    FOREIGN KEY (commande_id) REFERENCES commande(id),
    FOREIGN KEY (produit_id)  REFERENCES produit(id)
);

-- Données de départ
INSERT INTO client (id, nom, prenom, adresse) VALUES
    (1, 'Dupont', 'Jean',  '12 rue de Paris'),
    (2, 'Martin', 'Sophie', '5 avenue de Lyon');

INSERT INTO produit (id, nom, prix_ht, stock, type, date_limite) VALUES
    (1, 'Clavier',   25.0, 10, 'NORMAL',      NULL),
    (2, 'Souris',    15.0,  2, 'NORMAL',      NULL),
    (3, 'Chocolat',   3.5, 20, 'ALIMENTAIRE', 20270601),
    (4, 'Jus orange', 2.2, 15, 'ALIMENTAIRE', 20270115);
