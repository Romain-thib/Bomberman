# 🎮 Projet Bomberman en JavaFX

⚠️ **Ce dépôt est une copie du projet original (GitLab privé), rendue publique à des fins de présentation dans un portfolio.**

--- 
## Contexte du projet

Ce jeu a été développé dans le cadre d’un projet scolaire, réparti sur plusieurs séances de travaux pratiques. Nous avons été accompagnés pour structurer notre code, organiser les classes, et concevoir l’interface graphique avec JavaFX.

## Objectif du jeu

Le joueur incarne un personnage dont le but est d’éliminer tous les ennemis (ici 5) présents sur la carte. Pour cela, il dispose de **20 bombes réparties en 5 types différents**, chacune ayant un **rayon d’explosion**. Un ennemi est éliminé s’il se trouve dans la zone d’effet d’une bombe.

## Architecture du projet

Le projet est organisé selon une structure MVC (Modèle-Vue-Contrôleur) :

### Modèle

Contient les classes représentant la logique du jeu :

- `BombermanApplication`
- `BombermanController`
- `BombSelectionController`
- `AbstractBomb`
- `AbstractCharacter`
- `Bomb`
- `Bomberman`
- `ColumnBomb`
- `Enemy`
- `GameMap`
- `GameMapFactory`
- `IBombermanController`
- `LargeBomb`
- `Player`
- `RowBomb`
- `Tile`
- `TileContent`

### Vue

Utilise JavaFX pour afficher :

- Le terrain de jeu
- Les personnages
- Les effets d’explosion

### Contrôleur

Gère les interactions :

- Déplacement du joueur
- Pose de bombes
- Détection des collisions
- Mise à jour de l’état du jeu

## Fonctionnalités principales

- Déplacement fluide du joueur avec les touches directionnelles et pose des bombes avec la touche espace
- Pose de bombes avec une touche dédiée
- Gestion des explosions et de leur portée
- Suppression des ennemis touchés
- Interface graphique dynamique avec animations
- Possiblité d'arranger l'ordre des bombes dans un inventaire

## Technologies utilisées

- **JavaFX** pour l’interface graphique
- **Java** pour la logique du jeu
- **FXML** pour la définition des vues
