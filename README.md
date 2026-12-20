# UPPA Mobility



**Auteur :** BECHEIKH Mohamed Khalil – Groupe A



## Pourquoi le projet est dans `TP1/` ?
 Le dépôt `TOO` regroupe tout le travail du semestre. Juste parce qu'au débaut , je savais pas que tous les TP sont pour le meme projet (j'avais aussi un dossier `TP0` dans ce depot que j'ai supprimé). 



## Prérequis
> **Toutes les commandes ci-dessous se lancent depuis le dossier `TOO/`.**
- **Java 21** ou plus récent (JDK)
- **Docker** avec Docker Compose (base PostgreSQL)



## 1. Démarrer la base de données

```bash
docker compose up -d
```

Au premier lancement, les tables sont créées à partir de `schema.sql` :
attendre quelques secondes.

## 2. Compilation

```bash
javac --release 21 -d out -cp "lib/*" $(find TP1/UPPAMobility/src TP1/UPPAMobility/test -name "*.java")
```

## 3. Exécution

```bash
java -cp "out:lib/*" main
```

Le programme effectue un emprunt et une restitution, affiche le coût avec les deux
tarifs, puis sauvegarde les stations dans PostgreSQL et les recharge :

```
Fixed price      : 2.0 EUR
Per-minute price : 0.50 EUR

Active rentals   : 0
Campus Nord (capacity 5)
  EB-201 electric, battery 80%
Bibliotheque (capacity 3)
  B-104
```

Les événements sont écrits dans `TP1/UPPAMobility/mobility.log`.

## 4. Tests

```bash
java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp "out:lib/postgresql-42.7.8.jar" --scan-class-path
```

Résultat attendu : **27 tests réussis** (le conteneur doit être démarré).

## 5. Arrêter la base de données

```bash
docker compose down
```



## Avec VS Code

Ouvrir le dossier `TOO/`, lancer `main` avec **Run** et les tests depuis l'onglet **Testing**.
