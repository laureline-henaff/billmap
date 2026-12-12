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
- **Interface bilingue** : français et anglais.

## Technologies

<!-- readme-sync:start -->

| Tool | Version |
| --- | --- |
| Java (version minimale) | `21` |
| JavaFX (OpenJFX) | `21.0.13.1` |

<!-- readme-sync:end -->

- Maven pour compiler et lancer l’application
- Configuration historique IntelliJ IDEA et Eclipse pour Java 8 avec JavaFX

## Organisation du dépôt

| Dossier | Contenu |
| --- | --- |
| `billmap/src/main` | Modèle : `Billboard`, `Client`, `Location`, `Map`, `Date`, point d'entrée `Main` |
| `billmap/src/windows` | Fenêtres de l'application (fenêtre principale, gestion des clients, liste des panneaux…), ainsi que `StreetView`, un prototype de vue 3D qu'aucune fenêtre n'ouvre |
| `billmap/src/nodes` | Composants graphiques de la carte et des panneaux |
| `billmap/src/strings` | Textes de l'interface (français et anglais) |
| `MAP/` | Exemples de cartes |
| `Diagrammes/` | Diagrammes de gestion de projet et modèles UML, en PNG et SVG (voir [Diagrammes](#diagrammes)) |
| `Documents textes/` | [Fiche de définition étendue](Documents%20textes/fiche-de-definition.md) et [comptes rendus des réunions de projet](Documents%20textes/comptes-rendus-reunions.md), en Markdown et en ODT d'origine (voir [Réunions de projet](#réunions-de-projet)) |
| `Maquette/` | Maquettes des écrans, en PDF, PNG et SVG (voir [Maquettes](#maquettes)) |
| `Exemples-serialisation/` | Exemples de cours (2016) d'enregistrement d'objets Java dans un fichier avec `ObjectOutputStream`, la technique reprise pour sauvegarder les cartes : `liste-de-livres/` enregistre une `LinkedList`, `tableau-de-livres/` un tableau |

## Branches

| Branche | Rôle |
| --- | --- |
| `develop` | Branche par défaut, où se fait le travail. Chaque modification y arrive par une pull request. |
| `master` | Version à jour du projet, alignée sur `develop` par une pull request de `develop` vers `master`, fusionnée avec un commit de fusion (« Create a merge commit »), pas en squash. |
| [`rendu-final`](https://github.com/laureline-henaff/billmap/tree/rendu-final) | Archive du projet tel qu'il a été rendu le 22 juin 2019, à ne pas modifier. Elle contient le code final [`ProjetS2/`](https://github.com/laureline-henaff/billmap/tree/rendu-final/ProjetS2), le [rapport de projet](https://github.com/laureline-henaff/billmap/blob/rendu-final/Rapports%20de%20projet/Rapport_de_projet.pdf), le [manuel d'utilisation](https://github.com/laureline-henaff/billmap/blob/rendu-final/Rapports%20de%20projet/Manuel_d_utilisation_du_logiciel.txt), la [Javadoc](https://github.com/laureline-henaff/billmap/tree/rendu-final/Rapports%20de%20projet/Javadoc), le [diaporama de la soutenance](https://github.com/laureline-henaff/billmap/tree/rendu-final/Zone%20de%20d%C3%A9p%C3%B4t%20pour%20le%20diaporama) et l'application packagée dans [`Exécutables/`](https://github.com/laureline-henaff/billmap/tree/rendu-final/Ex%C3%A9cutables). |

`develop` part de l'état du projet au 7 juin 2019 : le code de `billmap/` n'intègre donc pas les deux dernières semaines de développement de 2019, qui ne sont que sur `rendu-final`.

## Diagrammes

Les diagrammes du projet sont dans `Diagrammes/`. Chacun existe en PNG et en SVG ; le SVG sert de source modifiable.

### Gestion de projet

| Diagramme | Fichier | Contenu |
| --- | --- | --- |
| Bête à cornes | [`Bête_à_cornes.PNG`](Diagrammes/B%C3%AAte_%C3%A0_cornes.PNG) | Expression du besoin : à qui le système rend service, sur quoi il agit, dans quel but |
| Diagramme des tâches (WBS) | [`Diagramme_des_taches.png`](Diagrammes/Diagramme_des_taches.png) | Découpage du projet en 4 lots et leurs sous-lots |
| Diagramme des responsabilités (OBS) | [`diagrammeResponsabilites.png`](Diagrammes/diagrammeResponsabilites.png) | Répartition des lots entre les membres du groupe |
| Réseau PERT | [`PertProject.png`](Diagrammes/PertProject.png) | Enchaînement des tâches et chemin critique (45 jours ouvrés) |
| GANTT | [`DiagrammeGANTT.png`](Diagrammes/DiagrammeGANTT.png) | Planning du 12 avril au 14 juin 2019 |
| SNI | [`SNI_panneaux__version1_.png`](Diagrammes/SNI_panneaux__version1_.png) | Schéma de navigation entre les écrans |

![Diagramme de GANTT](Diagrammes/DiagrammeGANTT.png)

### Modèle UML

Le modèle UML a été réalisé avec BOUML en cinq versions successives, chacune avec un diagramme de cas d'utilisation et, à partir de la version 2, un diagramme de classes.

| Version | Date | Cas d'utilisation | Classes | Nouveautés |
| --- | --- | --- | --- | --- |
| 1 | 23/04/2019 | [`cas-utilisation-v1.png`](Diagrammes/cas-utilisation-v1.png) | — | Premiers cas d'utilisation |
| 2 | 30/04/2019 | [`cas-utilisation-v2.png`](Diagrammes/cas-utilisation-v2.png) | [`classes-v2.png`](Diagrammes/classes-v2.png) | Relations « extend » et « include », paiement ; classes Client, Panneau et Location |
| 3 | 14/05/2019 | [`cas-utilisation-v3.png`](Diagrammes/cas-utilisation-v3.png) | [`classes-v3.png`](Diagrammes/classes-v3.png) | Cas « Gérer Maps » ; classes Map et Facture |
| 4 | 28/05/2019 | [`cas-utilisation-v4.png`](Diagrammes/cas-utilisation-v4.png) | [`classes-v4.png`](Diagrammes/classes-v4.png) | Classe ListeMap |
| 5 | 28/05/2019 | [`cas-utilisation-v5.png`](Diagrammes/cas-utilisation-v5.png) | [`classes-v5.png`](Diagrammes/classes-v5.png) | Multiplicités corrigées, calcul de la facture totale d'un client |

Version finale :

![Diagramme de cas d'utilisation, version 5](Diagrammes/cas-utilisation-v5.png)

![Diagramme de classes, version 5](Diagrammes/classes-v5.png)

## Maquettes

Les maquettes décrivent les écrans prévus pour l'application, une situation par page. Elles existent en deux versions, chacune en PDF (toutes les pages) et en une image PNG et SVG par page.

| Version | PDF | Pages |
| --- | --- | --- |
| V1 (avril 2019) | [`maquette-v1.pdf`](Maquette/maquette-v1.pdf) | Lancement, survol d'un panneau, liste des clients, enregistrement d'un client, clic sur un panneau libre, bientôt libre ou loué (dossier [`Maquette/v1`](Maquette/v1)) |
| V2 (juin 2019) | [`maquette-v2.pdf`](Maquette/maquette-v2.pdf) | Les mêmes, plus la liste des panneaux, l'ajout de cartes et le choix de la langue (dossier [`Maquette/v2`](Maquette/v2)) |

![Maquette V2, écran au lancement](Maquette/v2/01-lancement.png)

## Réunions de projet

L'équipe a fait le point sur l'avancement lors de trois réunions de suivi. Le détail est dans les [comptes rendus des réunions](Documents%20textes/comptes-rendus-reunions.md).

| Réunion | Terminé | En cours ou à faire | Problèmes et questions |
| --- | --- | --- | --- |
| 2 avril 2019 | Bête à cornes, besoins fonctionnels et non fonctionnels, contraintes, exclusions, diagrammes des tâches et des responsabilités | En cours : maquette, acteurs et risques, matrice RACI. À faire : diagrammes de PERT et de GANTT | Faut-il ajouter les clients des mairies et des publicistes dans la bête à cornes ? |
| 30 avril 2019 | Diagramme des cas d'utilisation | Diagramme de classes, SNI | Placement des panneaux sur la carte, importance à donner à chaque classe |
| 14 mai 2019 | Diagramme des cas d'utilisation | SNI (changement de carte, planches), diagramme de classes, modification des maquettes | |

## Lancer l'application

Avec un JDK 21 et Maven, exécuter depuis la racine du dépôt :

```sh
cd billmap
mvn clean javafx:run
```

### Lancement historique depuis l’IDE

1. Ouvrir le dossier `billmap` dans IntelliJ IDEA (ou Eclipse).
2. Utiliser un JDK 8 qui inclut JavaFX (Oracle JDK 8, par exemple).
3. Exécuter la classe `main.Main`.

## Mises à jour des versions

Dependabot vérifie chaque lundi les dépendances Maven (dont les correctifs d’OpenJFX 21 LTS) et les actions GitHub, puis propose les mises à jour par pull request vers `develop`. La CI lance `mvn verify` avec Java 21 et la dernière version stable de Temurin sur les pull requests et chaque semaine. Une montée de version du JDK minimum demande une modification du `pom.xml` et de la matrice de CI.

## Contexte

Projet de S2, IUT de Lannion, département Informatique, 2018-2019 (groupe G2.2).

Équipe : Laureline Hénaff, Louis Gaubert, Valentin Helary, Yanis Buis, Robin Jauzelon.

Évaluation finale : une soutenance orale le 18 juin 2019 et un rapport écrit en PDF, en trois parties (gestion de projet, conception, développement) qui commencent chacune par un paragraphe d'introduction.
