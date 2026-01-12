# TP 0 - Programmation orientée objet en Java

## Informations Générales
- **Auteur** : MBAINADJI
- **Numéro Étudiant** : 23U2272
- **Matière** : ICT 207 - Développement Logiciel en Java
- **Année Universitaire** : 2025-2026
- **Email** : nehemi.mbainadji@facsciences-uy1.cm

## Description du Projet
Ce projet contient une série d'exercices de programmation orientée objet en Java, organisés en différents dossiers correspondant aux diapositives du cours. Chaque exercice met en pratique des concepts spécifiques de la POO en Java.

## Structure du Projet

# TP_0 : 
## Structure principale du TP : 
``` 
TP_0_ICT207_MBAINADJI_NEHEMI_23U2272
├── Exo_diapo_22_24               #Pakage des POints
│   ├── Point.java                #constructeur
│   └── TestPoint.java            #classe de test
├── Exo_diapo_34                  #Packige des divisions
│   ├── Division.java             #constructeur
│   └── TestDivision.java         # classe de test
├── Exo_diapo_53                  #Package de La voiture
│   ├── Voiture.java              #constructeur
│   ├── VoitureElectrique.java    #-/-
│   └── testVoiture.java          #classe de test
├── Exo_diapo_55                  #Packge polymorphisme
│   ├── Bateau.java               #constructeur
│   ├── Testpolymorphisme.java    #classe de test
│   ├── Train.java                #constructeur
│   ├── Vehicule.java             #-/-
│   └── Voiture.java              #-/-
└── README.md
```

## Exercice 1: Classe Point (Diapos 22-24)

### Objectif
Implémenter une classe `Point` représentant un point dans un plan 2D avec différentes fonctionnalités.

### Fonctionnalités Implémentées
- **Constructeurs** :
  - `Point()` : Crée un point à l'origine (0,0)
  - `Point(double x, double y)` : Crée un point avec des coordonnées spécifiques
  - `Point(Point p)` : Constructeur de copie

- **Méthodes** :
  - `void afficher()` : Affiche les coordonnées du point
  - `double distance(Point p)` : Calcule la distance entre deux points
  - `void deplacer(double dx, double dy)` : Déplace le point de (dx, dy)

### Comment exécuter les tests
1. Compiler les fichiers :
   ```bash
   javac Exo_diapo_22_24/Point.java Exo_diapo_22_24/TestPoint.java
   ```
2. Exécuter la classe de test :
   ```bash
   java TP_0_ICT207_KAMGA_MUKAM_CHARLES_24G2128.Exo_diapo_22_24.TestPoint
   ```

## Exercice 2: Méthodes d'instance et de classe (Diapo 34)

### Objectif
Démontrer la différence entre les méthodes d'instance et les méthodes de classe (statiques) en Java.

### Fonctionnalités Implémentées
- **Classe `Division`** :
  - Méthode d'instance : `diviser(double a, double b)`
  - Méthode de classe (statique) : `diviser_static(double a, double b)`
  - Les deux méthodes gèrent le cas de la division par zéro

### Comment exécuter les tests
1. Compiler les fichiers :
   ```bash
   javac Exo_diapo_34/Division.java Exo_diapo_34/TestDivision.java
   ```
2. Exécuter la classe de test :
   ```bash
   java TP_0_ICT207_KAMGA_MUKAM_CHARLES_24G2128.Exo_diapo_34.TestDivision
   ```

## Exercice 3: Héritage et redéfinition (Diapo 53)

### Objectif
Illustrer le concept d'héritage en Java avec une hiérarchie de classes `Voiture` et `VoitureElectrique`.

### Fonctionnalités Implémentées
- **Classe `Voiture`** :
  - Attributs : `nom`, `puissance`, `estDemarre`, `vitesse`
  - Méthodes : `demarrer()`, `accelerer(double V)`, `afficher()`
  
- **Classe `VoitureElectrique`** (hérite de `Voiture`) :
  - Attribut supplémentaire : `typeChargeur`
  - Redéfinition de la méthode `afficher()` pour inclure le type de chargeur

### Comment exécuter les tests
1. Compiler les fichiers :
   ```bash
   javac Exo_diapo_53/Voiture.java Exo_diapo_53/VoitureElectrique.java Exo_diapo_53/testVoiture.java
   ```
2. Exécuter la classe de test :
   ```bash
   java TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_53.testVoiture
   ```

## Exercice 4: Polymorphisme (Diapo 55)

### Objectif
Démontrer le polymorphisme en Java avec une hiérarchie de classes de véhicules.

### Fonctionnalités Implémentées
- **Classe de base `Vehicule`** :
  - Méthode `seDeplacer()` (générique)
  
- **Classes dérivées** :
  - `Voiture` : Redéfinit `seDeplacer()` pour afficher "Roulant sur la route"
  - `Bateau` : Redéfinit `seDeplacer()` pour afficher "Flottant au dessus de l'eau"
  - `Train` : Redéfinit `seDeplacer()` pour afficher "Roulant sur les rails"

### Comment exécuter les tests
1. Compiler les fichiers :
   ```bash
   javac Exo_diapo_55/Vehicule.java Exo_diapo_55/Voiture.java Exo_diapo_55/Bateau.java Exo_diapo_55/Train.java Exo_diapo_55/Testpolymorphisme.java
   ```
2. Exécuter la classe de test :
   ```bash
   java TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_55.Testpolymorphisme
   ```

## Compilation et Exécution

Pour compiler et exécuter les différents exercices, utilisez les commandes `javac` et `java` avec le chemin complet du package.

## Remarques
- Assurez-vous d'avoir installé Java Development Kit (JDK) sur votre machine.
- Les chemins des packages doivent être respectés pour une compilation correcte.

