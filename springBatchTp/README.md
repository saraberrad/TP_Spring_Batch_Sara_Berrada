# TP Spring Batch – import de clients

**Étudiante : Sara Berrada**

Application qui lit un fichier CSV, transforme les noms et prénoms en majuscules puis enregistre les clients dans H2. Le job calcule ensuite le nombre de clients et génère un rapport PDF.

## Prérequis

- JDK 17 ou supérieur (Java 21 convient également).
- IntelliJ IDEA avec Maven.
- Connexion Internet pour télécharger les dépendances au premier lancement.
- Pas besoin de Docker, Kafka ni Postman.

**Choix technique :** Spring Boot 3.5.0 et Spring Batch 5.x (même version Spring Boot que le TP Kafka précédent), avec les imports Spring Batch 5 adaptés. Le sujet utilise Spring Boot 4.x. Les trois étapes métier sont conservées. L'auto-configuration Spring Boot initialise les tables Batch et démarre le job : ne pas ajouter @EnableBatchProcessing, qui désactiverait cette auto-configuration. Les getters/setters et injections par constructeur sont explicites afin de ne pas dépendre de Lombok.

## 1. Ouvrir et lancer

1. Décompresser le ZIP, puis dans IntelliJ : File > Open > dossier springBatchTp (avec pom.xml).
2. Accepter Trust Project et importer Maven.
3. Choisir le Project SDK 17 ou plus.
4. Ouvrir SpringBatchTpApplication.java et cliquer sur Run.
5. Attendre que les trois steps soient terminés. En cas de port 8080 occupé, modifier server.port dans application.properties, par exemple 8082, et utiliser ce port dans l'URL H2.

## 2. Vérifier la console

Les messages attendus comprennent :
- Début lecture
- Nombre total clients : 3
- Rapport PDF généré : [chemin absolu]/rapport-clients.pdf
- Job clientJob terminé avec le statut COMPLETED

## 3. Vérifier la base H2

Laisser l'application démarrée, puis ouvrir dans le navigateur :

http://localhost:8080/h2-console

| Paramètre | Valeur |
|---|---|
| Driver Class | org.h2.Driver |
| JDBC URL | jdbc:h2:mem:testdb |
| User Name | sa |
| Password | (laisser vide) |

Cliquer sur Connect. Exécuter les requêtes du fichier verification.sql, par exemple :

```sql
SELECT * FROM CLIENTS;
SELECT COUNT(*) FROM CLIENTS;
SELECT STEP_NAME, STATUS, READ_COUNT, WRITE_COUNT FROM BATCH_STEP_EXECUTION;
```

Résultat attendu : 3 clients avec noms et prénoms en majuscules (MOHAMMED, RACHID, NOUR), et trois steps COMPLETED. Le step d'import a un READ_COUNT et un WRITE_COUNT de 3.
La base H2 est en mémoire : elle est réinitialisée à chaque arrêt de l'application.

## 4. Vérifier le PDF

Ouvrir rapport-clients.pdf dans le dossier de travail du projet (son chemin absolu s'affiche dans la console). Il doit contenir RAPPORT D'IMPORT et Nombre total de clients : 3.
Il s'agit d'un fichier généré au lancement, volontairement absent du code source Git.

## 5. Architecture du job

clientJob :
1. importClienStep — ItemReader lit clients.csv, ItemProcessor met les noms/prénoms en majuscules, ItemWriter effectue les INSERT JDBC par chunks de 5.
2. statisticsStep — Tasklet compte les clients avec JpaRepository et place totalClients dans l'ExecutionContext du job.
3. pdfReportStep — Tasklet lit totalClients et génère le PDF iText.

Les étapes sont exécutées successivement. Si l'une échoue, les suivantes ne sont pas exécutées.

## 6. Test automatique

Dans IntelliJ, ouvrir SpringBatchTpApplicationTest.java et lancer le test.
Le test démarre le job sur une base H2 séparée, vérifie les 3 clients, les statuts Batch et le contenu du PDF généré dans target/.

## 7. Pousser sur GitHub

Dans IntelliJ, utiliser VCS > Share Project on GitHub (ou Git > GitHub > Share Project on GitHub), créer un dépôt TP-Spring-Batch et confirmer les fichiers à ajouter. Choisir la visibilité selon les consignes du professeur.

Alternative dans le terminal :

```powershell
git init
git add .
git commit -m "TP Spring Batch - Sara Berrada"
git branch -M main
git remote add origin URL_DU_DEPOT
git push -u origin main
```

Remplacer URL_DU_DEPOT par le lien du dépôt effectivement créé.
