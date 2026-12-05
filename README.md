# billmap

**Les panneaux publicitaires d'une ville, sur une seule carte.**

billmap est une application de bureau JavaFX qui sert à gérer le parc de panneaux publicitaires d'une ville : on place les panneaux sur une carte, on gère les clients et on suit les locations. Elle s'adresse aux mairies, aux collectivités (agglomérations, départements, régions) et aux publicistes.

## Objectifs

- Gérer les panneaux publicitaires d'une ville.
- Localiser les panneaux sur une carte (points cliquables).
- Gérer les réservations des panneaux (ajouter, modifier, annuler).
- Gérer les locations des panneaux.
- Gérer les clients (enregistrement, suppression, nombre de panneaux loués…).

## Fonctionnalités

- **Cartes** : créer une carte à partir d'une image, en changer, l'enregistrer et la recharger (fichiers stockés dans le dossier `maps/`). La carte se déplace en la faisant glisser et se zoome à la molette ou avec les boutons + et −.
- **Panneaux** : ajouter un panneau d'un clic droit sur la carte ou avec le bouton « Nouveau panneau », le supprimer d'un clic droit sur sa pastille. Chaque panneau s'affiche sous forme de pastille numérotée, dont la couleur indique l'état : bleu pour disponible, jaune pour bientôt libre, gris foncé pour loué. Un clic ouvre sa fiche dans le panneau de droite (adresse, tarif, durée minimale, client et location).
- **Filtres et recherche** : la légende de la carte affiche ou masque les panneaux par état, et la barre de recherche filtre par référence, adresse ou client.
- **Clients** : ajouter, modifier et supprimer les clients d'une carte (nom, adresse, e-mail, téléphone).
- **Locations** : depuis la fiche d'un panneau, le réserver pour un client (date de début, nombre de périodes, contenu affiché, montant calculé automatiquement), modifier ou renouveler sa location, ou l'annuler après confirmation. L'état du panneau se met à jour selon les dates : « bientôt libre » dans les 7 derniers jours, puis disponible à la fin de la location.
- **Vue « StreetView »** : prototype de vue 3D.
- **Interface bilingue** : français et anglais.

## Technologies

- Java 8
- JavaFX
- Projet IntelliJ IDEA (fichiers Eclipse également fournis)

## Organisation du dépôt

| Dossier | Contenu |
| --- | --- |
| `billmap/src/main` | Modèle : `Billboard`, `Client`, `Location`, `Map`, `Date`, point d'entrée `Main` |
| `billmap/src/windows` | Fenêtres de l'application (fenêtre principale, gestion des clients, liste des panneaux, StreetView…) |
| `billmap/src/nodes` | Composants graphiques de la carte et des panneaux |
| `billmap/src/strings` | Textes de l'interface (français et anglais) |
| `MAP/` | Exemples de cartes |
| `Diagrammes/` | Bête à cornes, WBS, OBS, PERT, GANTT, SNI, cas d'utilisation et modèles UML BOUML (`Gestion_Panneaux_pub*.zip`, avec un diagramme de cas d'utilisation et un diagramme de classes par version, en PNG et SVG) |
| `Documents textes/`, `Maquette/` | Fiche de définition, besoins, matrice RACI, maquettes |

## Lancer l'application

1. Ouvrir le dossier `billmap` dans IntelliJ IDEA (ou Eclipse).
2. Utiliser un JDK 8 qui inclut JavaFX (Oracle JDK 8, par exemple).
3. Exécuter la classe `main.Main`.

## Contexte

Projet de S2, IUT de Lannion, département Informatique, 2018-2019 (groupe G2.2).

Équipe : Laureline Hénaff, Louis Gaubert, Valentin Helary, Yanis Buis, Robin Jauzelon.
