# Fiche de définition étendue

**Gestion de panneaux publicitaires**, projet de S2

IUT de Lannion, département Informatique, année 2018-2019, groupe G2.2

| Membres de l'équipe |
|---|
| Laureline Hénaff |
| Louis Gaubert |
| Valentin Helary |
| Yanis Buis |
| Robin Jauzelon |

> Cette fiche reprend le contenu de [`fiche_de_definition_finale_G22.odt`](fiche_de_definition_finale_G22.odt), avec les diagrammes et les maquettes redessinés des dossiers [`Diagrammes/`](../Diagrammes) et [`Maquette/`](../Maquette).

## Sommaire

1. [Les enjeux du projet](#1-les-enjeux-du-projet)
2. [Analyse fonctionnelle](#2-analyse-fonctionnelle)
3. [Acteurs et risques](#3-acteurs-et-risques)
4. [Diagramme des tâches (WBS)](#4-diagramme-des-tâches-wbs)
5. [Diagramme des responsabilités (OBS)](#5-diagramme-des-responsabilités-obs)
6. [Matrice RACI](#6-matrice-raci)
7. [Diagramme de PERT](#7-diagramme-de-pert)
8. [Diagramme de GANTT](#8-diagramme-de-gantt)

## 1. Les enjeux du projet

### Les objectifs du projet

Pour définir précisément les enjeux du projet, nous avons réalisé une bête à cornes.

![Bête à cornes](../Diagrammes/B%C3%AAte_%C3%A0_cornes.PNG)

### Contexte

L'application est commanditée par des mairies ou des publicistes et est pensée pour être utilisée par ces derniers.

Nous pourrions la faire tester par des fonctionnaires de mairies ou des publicistes.

Nos partenaires potentiels sont les communes, les villes, les agglomérations, les départements et les régions.

## 2. Analyse fonctionnelle

### A) Besoins fonctionnels et non fonctionnels

| Besoins fonctionnels | Besoins non fonctionnels |
|---|---|
| Gestion du temps de location des panneaux | Possibilité de zoomer sur la carte |
| Localisation des panneaux sur la carte | Carte présentable (simple et claire) |
| Affichage d'informations générales au survol d'un panneau | Navigation fluide |
| Un clic sur un panneau affiche ses données : durée, tarifs, locataire, description de la visibilité du panneau | |
| Possibilité de réserver des panneaux | |
| Gestion des clients : ajouter, supprimer, modifier | |
| Déplacement sur la carte par glisser-déposer (cliqué-glissé) | |

### B) Contraintes et exclusions

**Contrainte** : réaliser une application de gestion de panneaux publicitaires complète, sans prérequis, accessible, et dans un délai restreint.

**Exclusions** : trois fonctions étaient exclues du projet en 2019. Deux ont été réalisées depuis.

| Exclusion de 2019 | Dans l'application actuelle |
|---|---|
| Street View | **Toujours exclue.** Le code contient un prototype de vue 3D (`StreetView.java` : quatre blocs qu'on fait tourner à la souris), mais aucune fenêtre de l'application ne l'ouvre. |
| Rendu visuel soigné (aspect graphique) | **Réalisé.** L'interface JavaFX a été modernisée avec une feuille de style (`billmap.css`), des icônes et des pastilles de couleur selon l'état des panneaux. |
| Recherche d'un panneau à partir d'une adresse | **Réalisée.** La barre de recherche filtre les panneaux par référence, adresse ou client. |

### C) Maquette du logiciel

Les écrans ci-dessous sont ceux de la maquette V1 (avril 2019). La maquette V2 (juin 2019) se trouve dans [`Maquette/v2/`](../Maquette/v2) et dans [`maquette-v2.pdf`](../Maquette/maquette-v2.pdf).

**Au lancement**

![Écran au lancement](../Maquette/v1/01-lancement.png)

**Au survol d'un panneau avec la souris**

![Survol d'un panneau](../Maquette/v1/02-survol.png)

**Après un clic sur « Voir liste clients »**

![Liste des clients](../Maquette/v1/03-liste-clients.png)

**Après un clic sur « Enregistrer clients »**

![Enregistrer un client](../Maquette/v1/04-enregistrer-client.png)

**Après un clic sur un panneau libre**

![Panneau libre](../Maquette/v1/05-panneau-libre.png)

**Après un clic sur un panneau dont la location expire bientôt**

![Panneau bientôt libre](../Maquette/v1/06-panneau-bientot-libre.png)

**Après un clic sur un panneau loué**

![Panneau loué](../Maquette/v1/07-panneau-loue.png)

## 3. Acteurs et risques

### Acteurs

Les acteurs sont les personnes qui vont influer sur le système et sur sa création.

| Rôle | Acteur |
|---|---|
| Maître d'ouvrage | Mouloud Kharoune |
| Maître d'œuvre | Louis Gaubert |
| Parties prenantes | Propriétaires terriens, équipe G2.2 |

### Risques principaux

Les risques les plus importants proviennent d'horizons différents :

- **Faible marge avant l'échéance** : il n'y a qu'une semaine de marge. Nous sommes donc presque en permanence dans la zone critique, ce qui fragilise énormément l'équipe en cas d'imprévu.
- **Flou possible sur l'utilisateur** : l'équipe n'a pas une vision tout à fait claire de ce que peut faire l'utilisateur du programme. Il y a donc un risque d'ajouter une fonction inutile ou d'oublier une fonction importante.
- **Aller plus loin que ce qui est demandé** : en voulant reproduire le plus fidèlement possible un projet réel, c'est-à-dire un résultat utilisable dans des conditions réelles, nous risquons des complications et un perfectionnisme inutiles ici, ce qui peut faire dépasser les délais.

## 4. Diagramme des tâches (WBS)

Pour mener à bien notre projet, nous avons réparti les tâches en plusieurs lots.

![Diagramme des tâches (WBS)](../Diagrammes/Diagramme_des_taches.png)

## 5. Diagramme des responsabilités (OBS)

Le diagramme des responsabilités nous a permis de répartir entre les membres de l'équipe les lots définis dans le diagramme des tâches.

![Diagramme des responsabilités (OBS)](../Diagrammes/diagrammeResponsabilites.png)

## 6. Matrice RACI

R : réalise, A : approuve, C : consulté, I : informé. Chaque sous-lot a un seul responsable « A ».

| Lot | Sous-lot | Louis | Yanis | Valentin | Laureline | Robin |
|---|---|:-:|:-:|:-:|:-:|:-:|
| Lot 1 | A : Ajouter des panneaux | R | A | I | I | C |
| | B : Gérer un panneau existant | R | A | I | I | |
| Lot 2 | C : Afficher la facture correspondant à la location | C | C | R, A | | C |
| | D : Utilisation de la location | A | R | I | I | |
| | E : Consulter la liste des panneaux loués | C | C | C | R, A | |
| Lot 3 | F : Gestion d'un client | | C | I | | R, A |
| | G : Gestion des réservations | | I | R, A | I | C |
| Lot 4 | H : Informations au survol | C | C | | R, A | C |
| | I : Informations complémentaires après un clic | A | R | | C | |

## 7. Diagramme de PERT

![Diagramme de PERT](../Diagrammes/PertProject.png)

## 8. Diagramme de GANTT

![Diagramme de GANTT](../Diagrammes/DiagrammeGANTT.png)
