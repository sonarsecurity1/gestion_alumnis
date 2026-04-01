# Gestion Alumnis 🎓

Bienvenue dans le dépôt du projet **Gestion Alumnis**. Il s'agit d'une application de gestion des anciens élèves (Alumni) développée avec **Spring Boot** (Java 17).

## 🛠️ Technologies & Stack Technique

L'application est construite sur l'écosystème Spring Boot et utilise les technologies suivantes :

- **Java 17**
- **Spring Boot 3.x**
  - **Spring Web MVC** : Pour l'architecture REST et les contrôleurs web.
  - **Spring Data JPA** : Intégration de l'ORM (Hibernate) pour manipuler les données.
  - **Spring Security & OAuth2 Client** : Authentification et autorisation (intégration de l'authentification Google OAuth2).
  - **Thymeleaf** : Moteur de template pour le rendu des vues côté serveur.
- **PostgreSQL** : Système de gestion de base de données relationnelle.
- **Lombok** : Pour réduire le code boilerplate (getters, setters, constructeurs, etc.).
- **Maven** : Outil de gestion des dépendances et de build.

## ⚙️ Prérequis

Avant de lancer le projet, assurez-vous d'avoir installé les éléments suivants sur votre machine :

- [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Maven](https://maven.apache.org/download.cgi) (optionnel, le wrapper Maven `mvnw` est inclus)
- [PostgreSQL](https://www.postgresql.org/download/)

## 🚀 Installation & Configuration

### 1. Cloner le dépôt
Clonez ce projet en local en utilisant Git :
```bash
git clone <url-de-votre-repo>
cd gestionAlumnis
```

### 2. Configuration de la base de données PostgreSQL
Créez une base de données locale destinée à l'application. Les informations de connexion par défaut dans le fichier `application.properties` sont :

- **URL de la base** : `jdbc:postgresql://localhost:5432/gestionAlumnis`
- **Nom d'utilisateur** : `postgres`
- **Mot de passe** : `passer`

Si votre configuration PostgreSQL est différente, mettez à jour le fichier `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/votre_base_de_donnees
spring.datasource.username=votre_utilisateur
spring.datasource.password=votre_mot_de_passe
```
*(Hibernate s'occupera de générer et mettre à jour automatiquement le schéma de la base de données grâce à `spring.jpa.hibernate.ddl-auto=update`)*

### 3. Configuration d'OAuth2 (Google)
L'authentification Google via OAuth2 est implémentée. Les clés actuelles dans `application.properties` sont à des fins de développement. 
Pour une utilisation en production ou si vous souhaitez utiliser votre propre API, veuillez modifier ces clés par celles de votre application Google Cloud Console :
```properties
spring.security.oauth2.client.registration.google.client-id=VOTRE_CLIENT_ID_GOOGLE
spring.security.oauth2.client.registration.google.client-secret=VOTRE_CLIENT_SECRET_GOOGLE
```

### 4. Lancer l'application
Vous pouvez lancer le projet en utilisant le wrapper Maven inclus. Ouvrez un terminal à la racine du projet et exécutez la commande suivante :

**Sous Windows :**
```cmd
mvnw spring-boot:run
```

**Sous Linux / macOS :**
```bash
./mvnw spring-boot:run
```

L'application sera ensuite accessible via votre navigateur à l'adresse suivante : [http://localhost:8080](http://localhost:8080)

## 🏗️ Structure du Projet

```
gestionAlumnis/
├── src/
│   ├── main/
│   │   ├── java/sn/esmt/gestionAlumnis/   # Code source Java (Contrôleurs, Services, Modèles, Repositories)
│   │   └── resources/
│   │       ├── application.properties     # Fichier de configuration Spring Boot
│   │       ├── static/                    # Fichiers statiques (CSS, JS, Images)
│   │       └── templates/                 # Vues Thymeleaf (.html)
│   └── test/                              # Tests unitaires et d'intégration
├── pom.xml                                # Configuration du build Maven et dépendances
└── README.md                              # Ce fichier !
```

## 👥 Auteur
Ce projet a été développé dans le cadre de la gestion moderne Java EE avec Spring Boot.
