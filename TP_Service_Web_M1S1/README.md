# API Gestion de Cours

API REST de gestion de cours universitaires (création, lecture, modification, suppression, patch et pagination), développée avec Spring Boot. Une documentation interactive est disponible via Swagger UI.

## Technologies

Java, Spring Boot, PostgreSQL, Maven

## Prérequis

- Java et Maven installés
- PostgreSQL démarré, avec une base `base_cours` créée
- JDK 17+ intallé car la version est:<java.version>17</java.version>

## Configuration

Dans `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/base_cours
spring.datasource.username=VOTRE_UTILISATEUR
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

> Adaptez le port (`5432` par défaut) à votre instance PostgreSQL.

## Lancement

Lancez la classe suivante depuis votre IDE:
## TpCourseApplication

L'application démarre sur http://localhost:8080.

## Documentation et tests

Swagger UI : http://localhost:8080/swagger-ui/index.html

Les endpoints `/api/**` sont publics : aucune authentification n'est nécessaire.

## Structure du projet

```text
src/main/java/com/travauxPratiques/CourseTp/
├── config/       # Sécurité et Swagger
├── controller/   # Endpoints REST
├── dto/          # Objets de transfert
├── exception/    # Gestion des erreurs
├── mapper/       # Conversion entité <-> DTO
├── entity/       # Entité JPA
├── repository/   # Accès aux données
└── service/      # Logique métier
```