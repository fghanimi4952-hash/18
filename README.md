# TP 18 : Implémentation d'un Service gRPC avec Spring Boot

Ce projet implémente un service gRPC pour la gestion de comptes bancaires en utilisant Spring Boot, Protocol Buffers (Protobuf), et une base de données H2.

## 🎯 Objectifs

- Configurer un projet Spring Boot avec gRPC
- Définir un service gRPC avec Protocol Buffers
- Implémenter un service gRPC complet
- Intégrer une base de données H2 avec Spring Data JPA
- Tester le service avec BloomRPC (ou un autre client gRPC)

## 📋 Prérequis

- **Java 20** ou supérieur
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA, Eclipse, VS Code, etc.)
- **BloomRPC** (optionnel, pour tester le service)

## 🚀 Installation et Démarrage

### 1. Cloner ou télécharger le projet

```bash
cd "nom-du-dossier-du-projet"
```

### 2. Compiler le projet

Le projet utilise Maven pour la gestion des dépendances. La compilation génère automatiquement les classes Java à partir du fichier `.proto`.

```bash
mvn clean compile
```

### 3. Démarrer l'application

```bash
mvn spring-boot:run
```

Ou depuis votre IDE :
- Exécuter la classe `GrpcApplication`

L'application démarre deux serveurs :
- **Serveur HTTP (REST)** : `http://localhost:8080`
- **Serveur gRPC** : `localhost:9090`

### 4. Accéder à la console H2

Pour visualiser la base de données :
- URL : `http://localhost:8080/h2-console`
- JDBC URL : `jdbc:h2:mem:testdb`
- Username : `sa`
- Password : (laisser vide)

## 📁 Structure du Projet

```
src/
├── main/
│   ├── java/ma/projet/grpc/
│   │   ├── entities/           # Entités JPA
│   │   │   └── Compte.java
│   │   ├── repositories/       # Interfaces Repository
│   │   │   └── CompteRepository.java
│   │   ├── services/           # Services métier
│   │   │   └── CompteService.java
│   │   ├── controllers/        # Implémentations gRPC
│   │   │   └── CompteServiceImpl.java
│   │   └── GrpcApplication.java  # Classe principale
│   ├── proto/                  # Fichiers Protobuf
│   │   └── CompteService.proto
│   └── resources/
│       └── application.properties
└── pom.xml
```

## 🔧 Technologies Utilisées

- **Spring Boot 3.1.0** : Framework Java pour créer des applications
- **gRPC 1.53.0** : Framework RPC pour les communications
- **Protocol Buffers 3.22.0** : Format de sérialisation des données
- **Spring Data JPA** : Abstraction pour l'accès aux données
- **H2 Database** : Base de données en mémoire
- **Lombok** : Réduction du code boilerplate (optionnel)

## 📡 Service gRPC

Le service `CompteService` expose 4 méthodes :

### 1. AllComptes
Récupère tous les comptes bancaires.

**Requête** : `GetAllComptesRequest` (vide)

**Réponse** : `GetAllComptesResponse` contenant la liste des comptes

### 2. CompteById
Récupère un compte par son identifiant.

**Requête** : `GetCompteByIdRequest` avec l'ID du compte

**Réponse** : `GetCompteByIdResponse` contenant le compte

### 3. TotalSolde
Calcule les statistiques globales sur les soldes.

**Requête** : `GetTotalSoldeRequest` (vide)

**Réponse** : `GetTotalSoldeResponse` contenant :
- Nombre de comptes (count)
- Somme des soldes (sum)
- Moyenne des soldes (average)

### 4. SaveCompte
Crée un nouveau compte bancaire.

**Requête** : `SaveCompteRequest` contenant les données du compte

**Réponse** : `SaveCompteResponse` contenant le compte créé avec son ID

## 🧪 Tester avec BloomRPC

### 1. Installer BloomRPC

Téléchargez BloomRPC depuis :
- **macOS** : [App Store](https://apps.apple.com/app/bloomrpc/id1531742708) ou [GitHub](https://github.com/uw-labs/bloomrpc/releases)
- **Windows/Linux** : [GitHub Releases](https://github.com/uw-labs/bloomrpc/releases)

### 2. Charger le fichier Protobuf

1. Ouvrez BloomRPC
2. Cliquez sur **File > Import Protobuf**
3. Sélectionnez le fichier `src/main/proto/CompteService.proto`
4. Le service `CompteService` devrait apparaître dans la liste

### 3. Configurer la connexion

1. Dans le champ **Host**, entrez : `localhost:9090`
2. Assurez-vous que l'application Spring Boot est démarrée

### 4. Tester les méthodes

#### Test SaveCompte (créer un compte)

```json
{
  "compte": {
    "solde": 1000.50,
    "dateCreation": "2024-01-15",
    "type": "COURANT"
  }
}
```

**Types disponibles** : `COURANT` ou `EPARGNE`

#### Test AllComptes (récupérer tous les comptes)

```json
{}
```

#### Test CompteById (récupérer un compte par ID)

Utilisez l'ID retourné par `SaveCompte` :

```json
{
  "id": "votre-id-ici"
}
```

#### Test TotalSolde (statistiques)

```json
{}
```

## 🔨 Commandes Maven Utiles

```bash
# Compiler le projet
mvn clean compile

# Compiler les fichiers .proto
mvn protobuf:compile

# Exécuter l'application
mvn spring-boot:run

# Créer un fichier JAR exécutable
mvn clean package

# Exécuter le JAR
java -jar target/grpc-service-1.0.0.jar

# Nettoyer le projet
mvn clean
```

## 📝 Notes Importantes

1. **Génération des classes Protobuf** : Les classes Java sont générées automatiquement lors de la compilation Maven (`mvn compile`). Elles se trouvent dans `target/generated-sources/protobuf/java/`.

2. **Base de données H2** : La base de données est en mémoire, ce qui signifie que toutes les données sont perdues à l'arrêt de l'application.

3. **Ports** : 
   - Port 8080 : Serveur HTTP (REST) et console H2
   - Port 9090 : Serveur gRPC

4. **Structure en couches** :
   - **Entities** : Représentation des données dans la base
   - **Repositories** : Accès aux données
   - **Services** : Logique métier
   - **Controllers (gRPC)** : Point d'entrée des requêtes gRPC

## 🐛 Résolution de Problèmes

### Erreur : "Classes Protobuf non trouvées"
```bash
mvn clean compile
```

### Erreur : "Port déjà utilisé"
Modifiez les ports dans `application.properties` :
```properties
server.port=8081
grpc.server.port=9091
```

### Erreur : "Java version incompatible"
Vérifiez votre version Java :
```bash
java -version
```
Assurez-vous d'utiliser Java 20 ou supérieur.

## 📚 Ressources

- [Documentation gRPC](https://grpc.io/docs/)
- [Documentation Protocol Buffers](https://protobuf.dev/)
- [Documentation Spring Boot](https://spring.io/projects/spring-boot)
- [Documentation Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [BloomRPC GitHub](https://github.com/uw-labs/bloomrpc)

## 👤 Auteur

Projet réalisé dans le cadre du TP 18 - Architecture Microservices

## 📄 Licence

Ce projet est à des fins éducatives.
