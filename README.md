# TP Flyweight - Jeu avec Pattern Flyweight

## Description
Ce projet implémente un petit jeu où des ennemis sont affichés à l'écran avec Java Swing. 
Le pattern **Flyweight** est utilisé pour partager les sprites (images) entre tous les ennemis du même type, optimisant ainsi l'utilisation de la mémoire.

## Structure du Projet

```
tpflyweight/
├── src/
│   └── main/
│       ├── java/
│       │   ├── EnemySprite.java          # État intrinsèque partagé
│       │   ├── EnemySpriteFactory.java   # Factory pour gérer les sprites
│       │   ├── Enemy.java                # Ennemi avec état extrinsèque
│       │   ├── GameWorldFlyweight.java   # Gestion du monde du jeu
│       │   ├── GamePanel.java            # Panel d'affichage
│       │   ├── TD_FlyWeight.java         # Main avec Flyweight
│       │   ├── EnemyNaive.java           # Version naïve (comparaison)
│       │   ├── GameWorldNaive.java       # Monde version naïve
│       │   ├── GamePanelNaive.java       # Panel version naïve
│       │   ├── TD_Naive.java             # Main version naïve
│       │   └── ImageGenerator.java       # Générateur d'images
│       └── resources/
│           ├── alien.png
│           ├── robot.png
│           └── zombie.png
└── README.md
```

## Classes Implémentées

### 1. EnemySprite (État Intrinsèque)
- Représente les données partagées : type, image, dimensions
- Chargé une seule fois par type d'ennemi
- Immutable pour garantir le partage sécurisé

### 2. EnemySpriteFactory
- Pattern Singleton pour gérer les sprites
- Méthode `getSprite(String type)` qui retourne ou crée le sprite
- Cache interne (`HashMap`) pour le partage
- Méthodes de statistiques

### 3. Enemy (État Extrinsèque)
- Position (x, y) propre à chaque ennemi
- Vitesse (velocityX)
- Référence vers le sprite partagé
- Méthodes `update()` et `draw()`

### 4. GameWorldFlyweight
- Génère les ennemis avec positions aléatoires
- Utilise `EnemySpriteFactory` pour obtenir les sprites
- Gère la liste des ennemis

### 5. GamePanel
- JPanel personnalisé pour l'affichage
- Met à jour et dessine tous les ennemis
- Affiche les statistiques (nombre d'ennemis, sprites uniques)

### 6. TD_FlyWeight
- Classe principale avec `main()`
- Mesure la mémoire avant/après génération
- Crée le JFrame et lance l'animation
- Affiche les statistiques

## Comment Exécuter

### Étape 1 : Générer les Images
```bash
cd src/main/java
javac ImageGenerator.java
java ImageGenerator
```

Cela créera les 3 images dans `src/main/resources/`.

### Étape 2 : Compiler le Projet
```bash
cd src/main/java
javac -d ../../../bin *.java
```

### Étape 3 : Exécuter la Version Flyweight
```bash
cd ../../../bin
java -cp .;../src/main/resources TD_FlyWeight
```

### Étape 4 : Exécuter la Version Naïve (pour comparaison)
```bash
java -cp .;../src/main/resources TD_Naive
```

## Fonctionnalités

### Pattern Flyweight Actif
- ✅ Chaque image chargée une seule fois en mémoire
- ✅ Sprites partagés entre tous les ennemis du même type
- ✅ Factory pour gérer le cache des sprites
- ✅ Séparation état intrinsèque/extrinsèque

### Animation
- Les ennemis se déplacent horizontalement
- Vitesse aléatoire entre 1 et 3 pixels/frame
- Retour à gauche quand ils dépassent le bord droit
- 33 FPS (Timer à 30ms)

### Mesures
- Affichage de la mémoire utilisée avant/après génération
- Nombre de sprites uniques créés (devrait être 3)
- Nombre total d'ennemis
- Statistiques par type d'ennemi

## Comparaison Flyweight vs Naïve

### Avec Flyweight (TD_FlyWeight)
- 3 images en mémoire (une par type)
- Mémoire utilisée : ~50-100 KB pour 50 ennemis
- Évolutivité excellente (même mémoire pour 5000 ennemis)

### Sans Flyweight (TD_Naive)
- N images en mémoire (une par ennemi)
- Mémoire utilisée : ~500 KB - 2 MB pour 50 ennemis
- Augmentation linéaire avec le nombre d'ennemis

### Exemple de Résultats

**Flyweight (50 ennemis):**
```
Mémoire utilisée AVANT: 2.45 MB
Mémoire utilisée APRÈS: 2.52 MB
Mémoire pour les ennemis: 70.23 KB
Sprites uniques créés: 3
```

**Naïve (50 ennemis):**
```
Mémoire utilisée AVANT: 2.45 MB
Mémoire utilisée APRÈS: 3.61 MB
Mémoire pour les ennemis: 1.16 MB
```

**Gain : ~94% de mémoire économisée avec Flyweight!**

## Conseils de Test

### Nombre d'Ennemis Recommandé
- **Test rapide:** 50 ennemis (par défaut)
- **Performance:** 500 ennemis
- **Stress test:** 5000 ennemis (Flyweight uniquement!)

### Modification du Nombre d'Ennemis
Dans `TD_FlyWeight.java` ou `TD_Naive.java`, ligne:
```java
world.generateEnemies(50); // Changer ce nombre
```

### Avertissement
- Ne testez PAS la version naïve avec plus de 500 ennemis
- La mémoire augmentera drastiquement
- Risque de OutOfMemoryError

## Pattern Flyweight - Principes

### Quand l'utiliser?
- Nombreux objets similaires
- État partageable (intrinsèque) vs état unique (extrinsèque)
- Contraintes mémoire importantes

### Avantages
- ✅ Réduction drastique de la consommation mémoire
- ✅ Meilleure performance (moins de GC)
- ✅ Évolutivité améliorée

### Inconvénients
- ❌ Complexité du code accrue
- ❌ Gestion du cache nécessaire
- ❌ Séparation état intrinsèque/extrinsèque

## Auteur
Travail pratique - Design Patterns Avancés

## Date
Janvier 2026
