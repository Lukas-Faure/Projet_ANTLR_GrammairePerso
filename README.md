# Projet : Analyseur & Interpréteur ANTLR4
**Auteur :** Lukas Faure

## Ce qui a été réalisé
Le projet implémente un interpréteur ANTLR4 incluant 9 bonus sur 10 et une extension if-else :

* **Types supportés** : `int`, `array`, `real` (Bonus), `boolean` (Bonus).
* **Calculs de base** : `sum`, `mul`, `min`, `max`, `sort`.
* **Statistiques & Ensembles (bonus)** : `secondmin`, `secondmax`, `median`, `union`, `intersection`, `difference`.
* **Bonus** :
    * `nbvalsup <seuil> <vecteur>` : Compte les valeurs supérieures.
    * `mean` / `isempty` : Opérations dédiées aux types `real` et `boolean`.
    * `map <op> <valeur> <vecteur>` : Application d'une opération sur tout un tableau.
    * **Slicing** : `v1[start..end]` pour extraire une sous-partie de vecteur.
    * **Saisie Interactive** : Mots-clés `readarray` et `readint` (saisie utilisateur en temps réel).
    * **Tests de conditions** : Blocs `if { ... } else { ... }` fonctionnels.

## Contenu des tests
Le dossier `tests/` contient des fichiers validant les briques du langage :

| Fichier | Ce qu'il teste                                                   |
| :--- |:-----------------------------------------------------------------|
| `01` à `02` | Opérations de base et affectations de variables.                 |
| `03` à `04` | Gestion des erreurs (erreurs de syntaxe et typage sémantique).   |
| `05` | Utilisation des variables dans les opérations (`sum v1`).        |
| `06` | Fonctions (`median`, `secondmin`, `secondmax`).                  |
| `07` | Logique d'ensembles (`union`, `intersection`, `difference`).     |
| `08` | Comptage avec seuil (`nbvalsup`).                                |
| `09` à `10` | Nouveaux types `real` et `boolean` (`mean`, `isempty`).          |
| `11` | La fonction `map` (add, mul, sub, div).                          |
| `12` à `13` | Le slicing                                                       |
| `14` à `15` | Saisies interactives et anonymes (`readarray`, `readint`).       |
| `16` | Structure conditionnelle `if / else`.                            |
| `17` | Erreurs sémantiques (variable non déclarée, mauvais paramètres). |

## Exécution
Pour faciliter la navigation entre les tests :

1. Lancer la classe **`app.TestRunner`**.
2. Entrer le numéro de test souhaité.
3. Le programme affiche automatiquement votre trace d'exécution en haut suivie de la trace attendue (chargée depuis `expected_traces` qui contient la trace de tout les tests) pour vérifier directement.