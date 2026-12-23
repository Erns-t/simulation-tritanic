# Simulation Tri'Tanic

Petite simulation en Java d'un bateau-robot qui nettoie un port, dans la console.

## Contexte

Tri'Tanic est notre projet de robot nettoyeur de port : un bateau qui ramasse les déchets
flottants avec un convoyeur et qui rejette à l'arrière ce qui n'est pas un déchet.

Pour le TP CN3 sur GitHub, le programme reprend cette idée en version simplifiée : le port est
une grille de 10 x 6 cases et le robot se déplace d'une case à la fois.

## Objectifs

- simuler une mission complète : partir du quai, nettoyer le port, revenir
- prendre en compte la batterie et la place limitée à bord
- pratiquer la programmation objet en Java
- utiliser Git et GitHub pour suivre les étapes du projet

## Fonctionnalités réalisées

- affichage du port avec 12 objets placés au hasard
- mode manuel : z (haut), q (gauche), s (bas), d (droite), x pour quitter
- mode automatique : le robot va vers l'objet le plus proche et garde assez de batterie pour rentrer
- tri : les déchets sont gardés, les poissons et les algues sont relâchés
- 40 déplacements par batterie et 5 déchets maximum à bord, il faut repasser au quai
- bilan à la fin de la mission
- quelques tests dans `TestSimulation.java`

Sur la grille : `R` = robot, `Q` = quai, `o` = objet, `.` = eau

## Technologies utilisées

- Java (version 11 minimum)
- VS Code
- Git et GitHub

## Lancer le programme

Avec VS Code : ouvrir le dossier, puis `src/Main.java`, et cliquer sur Run.

Avec un terminal :

```
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

Pour les tests : `java -cp bin TestSimulation`

## Améliorations possibles

- ajouter des obstacles (bateaux, pontons)
- tester d'autres stratégies pour le mode automatique
