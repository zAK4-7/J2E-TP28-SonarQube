# TP28 — SonarQube local : analyse d'un projet Java Maven

SonarQube 10.6 (Docker + PostgreSQL), projet `Student_class` créé en mode **Manually**, token généré, analyse via `mvn clean verify sonar:sonar`.

## Quality Gate : Passed

![Overview](docs/01-overview-qualitygate.png)

| Métrique | Valeur mesurée |
|---|---|
| Lines of Code | **188** |
| Code Smells | **2** |
| Bugs | 0 |
| Vulnerabilities | 0 |
| Security Hotspots | 0 |
| Coverage | **82.8 %** |
| Duplications | 0.0 % |
| Complexity | 40 |
| Cognitive complexity | 34 |
| Debt (sqale_index) | 10 min |
| **Quality Gate** | **OK / Passed** |

## Issues détectées

![Issues](docs/02-issues.png)

```
[CODE_SMELL/MAJOR] java:S1068  Student.java:17       Remove this unused "internalCode" private field.
[CODE_SMELL/MAJOR] java:S1172  StudentGroup.java:28  Remove this unused method parameter "ignored".
```

Deux vrais défauts, avec leur règle Sonar et leur ligne exacte.

## Commandes réellement exécutées

```bash
# 1. SonarQube
docker run -d --name sonarqube-db -e POSTGRES_DB=sonarqube \
  -e POSTGRES_USER=sonar -e POSTGRES_PASSWORD=sonar_pass postgres:16-alpine
docker run -d --name sonarqube -p 9999:9000 \
  -e SONAR_JDBC_URL=jdbc:postgresql://sonarqube-db:5432/sonarqube \
  -e SONAR_JDBC_USERNAME=sonar -e SONAR_JDBC_PASSWORD=sonar_pass \
  --link sonarqube-db:sonarqube-db sonarqube:10.6-community

# 2. Projet + token (API)
curl -u admin:PASSWORD -X POST "localhost:9999/api/projects/create" \
     -d "project=Student_class&name=Student_class"
curl -u admin:PASSWORD -X POST "localhost:9999/api/user_tokens/generate" \
     -d "name=analyze-student-class"

# 3. Analyse
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=Student_class \
  -Dsonar.host.url=http://localhost:9999 \
  -Dsonar.login=$TOKEN
```

Sortie : `[INFO] ANALYSIS SUCCESSFUL, you can find the results at: http://localhost:9999/dashboard?id=Student_class`

## Structure

```
src/main/java/com/oussama/sonar/
├── Student.java          # champ inutilisé (S1068), imbrication profonde
├── StudentGroup.java     # paramètre inutilisé (S1172)
└── GradeCalculator.java
src/test/java/...          # 11 tests JUnit 5, couverture 82.8 %
```

## Lecture des résultats (compte rendu)

Ordre de correction recommandé par le TP : **Bugs → Vulnerabilities/Hotspots → Code Smells → Coverage**.

Ici : 0 bug, 0 vulnérabilité, donc le travail porte sur les 2 code smells et la couverture (82,8 %, déjà correcte). Le Quality Gate passe car aucune condition bloquante n'est violée.

## Points durs rencontrés

- **SonarQube exige de changer le mot de passe `admin`** à la première connexion, sinon l'API renvoie `401` sur toutes les créations de projet.
- **SonarQube 10.6 refuse de démarrer sans PostgreSQL** en Community : la configuration par défaut (H2 embarqué) est supprimée depuis la 7.9.
- **`--link` est nécessaire** pour que le conteneur `sonarqube` résolve `sonarqube-db` (pas de réseau compose ici, commandes `docker run` brutes du TP).
- **Le token ne doit jamais être commité** : il est passé en argument Maven, puis révoqué. `sonar.login` en clair dans le `pom.xml` serait une fuite.
- **`sonar:sonar` seul ne mesure pas la couverture** : il faut `verify` (ou au moins `test`) avant, avec le agent JaCoCo pour produire `jacoco.xml`.
- **Port 9000 déjà utilisé** sur cette machine → `-p 9999:9000`, d'où `sonar.host.url=http://localhost:9999`.
