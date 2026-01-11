package ma.projet.grpc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot avec gRPC.
 * 
 * L'annotation @SpringBootApplication est une annotation composite qui combine :
 * - @Configuration : Indique que cette classe contient des configurations Spring
 * - @EnableAutoConfiguration : Active la configuration automatique de Spring Boot
 * - @ComponentScan : Active le scan des composants Spring dans le package et ses sous-packages
 * 
 * Cette classe sert de point d'entrée pour l'application.
 */
@SpringBootApplication
public class GrpcApplication {

    /**
     * Méthode principale qui démarre l'application Spring Boot.
     * 
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        // Démarre l'application Spring Boot
        // Cela va :
        // 1. Initialiser le contexte Spring
        // 2. Scanner et charger tous les composants (@Service, @Repository, @GrpcService, etc.)
        // 3. Démarrer le serveur web (port 8080)
        // 4. Démarrer le serveur gRPC (port 9090)
        // 5. Initialiser la base de données H2
        SpringApplication.run(GrpcApplication.class, args);
        
        System.out.println("=========================================");
        System.out.println("Application Spring Boot gRPC démarrée !");
        System.out.println("=========================================");
        System.out.println("Serveur HTTP (REST) : http://localhost:8080");
        System.out.println("Serveur gRPC : localhost:9090");
        System.out.println("Console H2 : http://localhost:8080/h2-console");
        System.out.println("=========================================");
    }
}
