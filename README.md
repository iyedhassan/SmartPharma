# PharmaGest

**PharmaGest** est une application desktop développée en **Java** pour la gestion d’une pharmacie.
Elle permet de gérer les médicaments, les clients, les ordonnances, le stock et les utilisateurs à travers une interface graphique simple et organisée.

## Fonctionnalités principales

* Authentification des utilisateurs
* Gestion des médicaments
* Gestion du stock
* Gestion des clients
* Gestion des ordonnances
* Recherche et consultation des données
* Interface graphique avec Java Swing
* Organisation du projet en couches : modèles, vues et contrôleurs

## Technologies utilisées

* Java
* Java Swing
* JDBC
* MySQL
* Architecture MVC

## Objectif du projet

L’objectif de ce projet est de faciliter la gestion quotidienne d’une pharmacie en centralisant les informations importantes dans une seule application.
L’application permet de gagner du temps, de réduire les erreurs de gestion et d’assurer un meilleur suivi du stock et des ordonnances.

## Structure du projet

```text
src/
├── models/
├── views/
├── controllers/
├── database/
└── main/
```

## Installation

1. Cloner le projet :

```bash
git clone https://github.com/username/pharmagest.git
```

2. Ouvrir le projet avec un IDE Java :

```text
Eclipse, IntelliJ IDEA ou NetBeans
```

3. Importer la base de données MySQL si elle existe.

4. Configurer la connexion à la base de données dans le fichier de configuration.

5. Lancer la classe principale du projet.

## Configuration de la base de données

Créer une base de données MySQL, par exemple :

```sql
CREATE DATABASE pharmacie;
```

Puis vérifier les paramètres de connexion :

```java
String url = "jdbc:mysql://localhost:3306/pharmacie";
String user = "root";
String password = "";
```

## Utilisation

Après le lancement de l’application :

1. Se connecter avec un compte utilisateur.
2. Accéder au tableau de bord.
3. Gérer les médicaments, clients et ordonnances.
4. Suivre l’état du stock.
5. Ajouter, modifier ou supprimer les informations selon les besoins.

## Exemple de modules

* Module médicaments
* Module clients
* Module ordonnances
* Module stock
* Module utilisateurs
* Module authentification


## Licence

Ce projet est réalisé dans un cadre académique.
