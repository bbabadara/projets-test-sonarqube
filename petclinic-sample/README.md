# PetClinic Sample

Application Spring Boot pour les exercices de formation SonarQube.

## Fonctionnalités

- Gestion des propriétaires de pets
- Gestion des vétérinaires
- Gestion des visites

## Prérequis

- Java 17+
- Maven 3.9+

## Installation

```bash
mvn clean install
```

## Utilisation

```bash
mvn spring-boot:run
```

L'application est accessible sur http://localhost:8080

## Analyse SonarQube

```bash
mvn sonar:sonar
```

Ou avec le Scanner CLI :

```bash
sonar-scanner -Dsonar.projectKey=petclinic-sample -Dsonar.sources=src/main/java -Dsonar.host.url=http://localhost:9000
```
