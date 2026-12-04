# affimap

**Les panneaux publicitaires d'une ville, sur une seule carte.**

affimap est une application de bureau JavaFX qui sert à gérer le parc de panneaux publicitaires d'une ville : on place les panneaux sur une carte, on gère les clients et on suit les locations. Elle s'adresse aux mairies, aux collectivités (agglomérations, départements, régions) et aux publicistes.

## Objectifs

- Gérer les panneaux publicitaires d'une ville.
- Localiser les panneaux sur une carte (points cliquables).
- Gérer les réservations des panneaux (ajouter, modifier, annuler).
- Gérer les locations des panneaux.
- Gérer les clients (enregistrement, suppression, nombre de panneaux loués…).

## Fonctionnalités

- **Cartes** : créer une carte à partir d'une image, en changer, l'enregistrer et la recharger (fichiers stockés dans le dossier `maps/`).
- **Panneaux** : ajouter un panneau d'un clic droit sur la carte, le supprimer de la même façon. Chaque panneau s'affiche sous forme de point ; un clic ouvre sa fiche (tarif, adresse, référence) et les actions de location selon son état : disponible, bientôt disponible ou loué.
- **Clients** : ajouter, modifier et supprimer les clients d'une carte (nom, adresse, e-mail, téléphone).
- **Locations** : réserver un panneau, renouveler, modifier ou annuler une location.
- **Vue « StreetView »** : prototype de vue 3D.
- **Interface bilingue** : français et anglais.

## Technologies

- Java 8
- JavaFX
- Projet IntelliJ IDEA (fichiers Eclipse également fournis)

## Organisation du dépôt

| Dossier | Contenu |
| --- | --- |
| `ProjetS2/src/main` | Modèle : `Billboard`, `Client`, `Location`, `Map`, `Date`, point d'entrée `Main` |
| `ProjetS2/src/windows` | Fenêtres de l'application (fenêtre principale, gestion des clients, liste des panneaux, StreetView…) |
| `ProjetS2/src/nodes` | Composants graphiques de la carte et des panneaux |
| `ProjetS2/src/strings` | Textes de l'interface (français et anglais) |
| `MAP/` | Exemples de cartes |
| `Diagrammes/`, `diagramme cas d'utilisation/` | Bête à cornes, WBS, OBS, PERT, GANTT, cas d'utilisation |
| `Documents textes/`, `Maquette/` | Fiche de définition, besoins, matrice RACI, maquettes |

## Lancer l'application

1. Ouvrir le dossier `ProjetS2` dans IntelliJ IDEA (ou Eclipse).
2. Utiliser un JDK 8 qui inclut JavaFX (Oracle JDK 8, par exemple).
3. Exécuter la classe `main.Main`.

## Contexte

Projet de S2, IUT de Lannion, département Informatique, 2018-2019 (groupe G2.2).

Équipe : Laureline Hénaff, Louis Gaubert, Valentin Helary, Yanis Buis, Robin Jauzelon.
