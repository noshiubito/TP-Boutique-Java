# TP Boutique

Petit programme Java qui gère des clients, des commandes et des produits,
avec de l'**héritage**, une **interface**, des **tests unitaires** et une **base de données MySQL lancée avec Docker**.

## Les classes

- `Personne` : classe **mère** (abstraite) avec id, nom, prénom
- `Client` : **hérite de** `Personne` (`extends`), ajoute l'adresse et la liste des commandes
- `Produit` : un produit avec son prix, son stock et sa TVA (20 %)
- `ProduitAlimentaire` : **hérite de** `Produit`, ajoute une date limite et **redéfinit** la TVA (5,5 %)
- `Commande` : une commande, la liste de ses produits et la livraison choisie
- `Livraison` : **interface** (un contrat) avec `getNom()` et `calculerFrais(commande)`
- `LivraisonDomicile` : **implémente** `Livraison`, 5 € de frais, gratuite à partir de 50 € HT
- `PointRelais` : **implémente** `Livraison`, toujours 2 €
- `BaseDeDonnees` : fait le lien avec MySQL (JDBC) : lire, ajouter, enregistrer
- `Main` : le programme qui teste tout

## L'héritage en résumé

```
        Personne (abstract)              Produit
            ▲                               ▲
            │ extends                       │ extends
          Client                    ProduitAlimentaire
```

- `extends` : la classe fille récupère les attributs et méthodes de la classe mère.
- `super(...)` : dans le constructeur de la fille, appelle le constructeur de la mère.
- `@Override` : la fille remplace une méthode de la mère (`getTauxTVA()` donne 5,5 % au lieu de 20 %).
- Polymorphisme : `Produit p = new ProduitAlimentaire(...)` marche, et `p.prixTTC()` utilise la bonne TVA.

## L'interface en résumé

- Une interface est un **contrat** : elle dit quelles méthodes il faut, sans écrire leur code.
- `implements` : la classe s'engage à écrire toutes les méthodes du contrat.
- `Commande` connaît seulement `Livraison` : pour ajouter un nouveau mode de livraison,
  on crée une nouvelle classe, sans modifier `Commande`.

La livraison choisie n'est pas enregistrée dans la base de données.

## Lancer les tests unitaires (JUnit 5)

Les tests sont dans le dossier `test` et n'ont pas besoin de Docker.

Dans Eclipse : clic droit sur le dossier `test` > Run As > JUnit Test.
Barre verte = tous les tests passent, barre rouge = au moins un test a échoué.

JUnit est le fichier `lib/junit-platform-console-standalone-1.11.4.jar`, déjà déclaré dans `.classpath`.
Si Eclipse ne le voit pas : clic droit sur le projet > Refresh (F5).

## La base de données

Fichiers :
- `docker-compose.yml` : lance MySQL (port 3306) et phpMyAdmin (port 8080)
- `docker/init.sql` : crée les tables `client`, `produit`, `commande`, `commande_produit` et met des données de départ

Dans la table `produit`, la colonne `type` vaut `NORMAL` ou `ALIMENTAIRE` :
le Java crée un `Produit` ou un `ProduitAlimentaire` selon cette valeur.

## Comment lancer (étape par étape)

### 1. Lancer la base avec Docker

Ouvrir **Docker Desktop**, puis dans un terminal, dans le dossier du projet :

```
docker compose up -d
```

Vérifier : ouvrir http://localhost:8080 (phpMyAdmin) → base `boutique` → les tables sont là.

### 2. Le driver MySQL (fichier .jar)

Java a besoin d'un "driver" pour parler à MySQL.
Le fichier `lib/mysql-connector-j-9.1.0.jar` doit être dans le dossier `lib`.
(Téléchargeable sur https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/9.1.0/mysql-connector-j-9.1.0.jar)

Il est déjà déclaré dans le projet Eclipse (fichier `.classpath`).
Si Eclipse ne le voit pas : clic droit sur le projet > Refresh (F5).

### 3. Lancer le programme dans Eclipse

1. File > Import > General > Existing Projects into Workspace
2. Choisir le dossier du projet
3. Clic droit sur `Main.java` > Run As > Java Application

Le programme affiche les clients et produits lus dans la base, puis enregistre une nouvelle commande.

### Arrêter / remettre à zéro

```
docker compose down        # arrête (les données sont gardées)
docker compose down -v     # arrête ET efface les données (init.sql sera relancé au prochain up)
```

### Problèmes fréquents

- `Communications link failure` → Docker n'est pas lancé : `docker compose up -d`
- `No suitable driver` → le fichier .jar n'est pas dans `lib/`
- Le port 3306 est déjà pris (WAMP / XAMPP lancé) → arrêter WAMP, ou mettre `"3307:3306"`
  dans `docker-compose.yml` et `localhost:3307` dans `BaseDeDonnees.java`

## Diagramme UML

Fichier draw.io : `uml/diagramme_uml.drawio`

![Diagramme UML](uml/diagramme_uml.png)
