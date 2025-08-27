# Gestion Scolarité ISEP Diamnadio

## Description
Application Spring Boot pour la gestion de la scolarité de l'ISEP Diamnadio. Cette API permet de gérer les apprenants, enseignants et formateurs.

## Technologies utilisées
- **Spring Boot 3.4.5**
- **Spring Data JPA**
- **MySQL**
- **Java 21**
- **Maven**

## Structure du projet

```
src/main/java/sn/edu/isepdiamnadio/dbe/GestionScolarite/
├── controllers/          # Contrôleurs REST
│   ├── ApprenantController.java
│   ├── EnseignantController.java
│   ├── FormateurController.java
│   └── MainController.java
├── entities/            # Entités JPA
│   ├── Apprenant.java
│   ├── Enseignant.java
│   └── Formateurs.java
├── repositories/        # Repositories Spring Data
│   ├── ApprenantRepository.java
│   ├── EnseignantRepository.java
│   └── FormateurRepository.java
├── services/           # Services métier
│   ├── ApprenantService.java
│   ├── EnseignantService.java
│   └── FormateurService.java
├── startups/           # Initialisation des données
│   ├── InitApprenant.java
│   ├── InitEnseignant.java
│   └── InitFormateur.java
└── config/             # Configuration
    └── CorsConfig.java
```

## Configuration

### Base de données
L'application utilise MySQL. Assurez-vous d'avoir :
- MySQL installé et en cours d'exécution
- Une base de données nommée `gestion_scolaire`
- Un utilisateur avec les privilèges appropriés

### Configuration dans `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gestion_scolaire
spring.datasource.username=root
spring.datasource.password=diop2003
spring.jpa.hibernate.ddl-auto=create
server.port=8081
```

## Installation et démarrage

1. **Cloner le projet**
   ```bash
   git clone <repository-url>
   cd projet-spring
   ```

2. **Compiler le projet**
   ```bash
   mvn clean compile
   ```

3. **Lancer l'application**
   ```bash
   mvn spring-boot:run
   ```

L'application sera accessible sur `http://localhost:8081`

## API Endpoints

### Informations générales
- `GET /` - Informations sur l'API
- `GET /health` - Vérification de l'état de l'application

### Apprenants
- `GET /apprenants` - Récupérer tous les apprenants
- `GET /apprenants/{id}` - Récupérer un apprenant par ID
- `POST /apprenants` - Créer un nouvel apprenant
- `PUT /apprenants/{id}` - Modifier un apprenant
- `DELETE /apprenants/{id}` - Supprimer un apprenant

### Enseignants
- `GET /enseignants` - Récupérer tous les enseignants
- `GET /enseignants/{id}` - Récupérer un enseignant par ID
- `POST /enseignants` - Créer un nouvel enseignant
- `PUT /enseignants/{id}` - Modifier un enseignant
- `DELETE /enseignants/{id}` - Supprimer un enseignant

### Formateurs
- `GET /formateurs` - Récupérer tous les formateurs
- `GET /formateurs/{id}` - Récupérer un formateur par ID
- `POST /formateurs` - Créer un nouveau formateur
- `PUT /formateurs/{id}` - Modifier un formateur
- `DELETE /formateurs/{id}` - Supprimer un formateur

## Exemples d'utilisation

### Créer un apprenant
```bash
curl -X POST http://localhost:8081/apprenants \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Diop",
    "prenom": "Aliou",
    "promo": 2024
  }'
```

### Récupérer tous les apprenants
```bash
curl http://localhost:8081/apprenants
```

### Modifier un apprenant
```bash
curl -X PUT http://localhost:8081/apprenants/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Diop",
    "prenom": "Aliou Modifié",
    "promo": 2024
  }'
```

## Fonctionnalités

### Gestion des erreurs
- Gestion appropriée des erreurs 404 pour les ressources non trouvées
- Messages d'erreur explicites
- Réponses HTTP appropriées

### Initialisation automatique
- Chargement automatique de données de test au démarrage
- Vérification pour éviter la duplication des données

### CORS
- Configuration CORS pour permettre les requêtes cross-origin
- Support pour les applications frontend

## Développement

### Ajouter une nouvelle entité
1. Créer l'entité dans le package `entities`
2. Créer le repository dans le package `repositories`
3. Créer le service dans le package `services`
4. Créer le contrôleur dans le package `controllers`
5. Ajouter l'initialisation dans le package `startups` si nécessaire

### Tests
Pour exécuter les tests :
```bash
mvn test
```

## Auteur
ISEP Diamnadio - Projet de gestion de scolarité

## Licence
Ce projet est destiné à un usage éducatif.
