package ma.projet.grpc.controllers;

import io.grpc.stub.StreamObserver;
import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.services.CompteService;
import ma.projet.grpc.stubs.*;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service gRPC pour la gestion des comptes bancaires.
 * 
 * Cette classe étend CompteServiceGrpc.CompteServiceImplBase, qui est générée
 * automatiquement par le compilateur Protobuf à partir du fichier .proto.
 * 
 * L'annotation @GrpcService permet à Spring Boot de détecter et d'enregistrer
 * automatiquement cette classe comme un service gRPC.
 */
@GrpcService
public class CompteServiceImpl extends CompteServiceGrpc.CompteServiceImplBase {
    
    /**
     * Service métier pour la gestion des comptes.
     * Injecté automatiquement par Spring via le constructeur.
     */
    private final CompteService compteService;
    
    /**
     * Constructeur avec injection de dépendance.
     * Spring injecte automatiquement le CompteService.
     * 
     * @param compteService Le service métier des comptes
     */
    public CompteServiceImpl(CompteService compteService) {
        this.compteService = compteService;
    }
    
    /**
     * Récupère tous les comptes de la base de données.
     * 
     * Cette méthode est appelée lorsqu'un client gRPC fait une requête AllComptes.
     * 
     * @param request La requête gRPC (vide dans ce cas)
     * @param responseObserver L'observateur pour envoyer la réponse au client
     */
    @Override
    public void allComptes(GetAllComptesRequest request, StreamObserver<GetAllComptesResponse> responseObserver) {
        // Récupération de tous les comptes depuis la base de données
        List<Compte> comptes = compteService.findAllComptes();
        
        // Conversion des entités JPA en messages Protobuf
        List<ma.projet.grpc.stubs.Compte> grpcComptes = comptes.stream()
                .map(compte -> ma.projet.grpc.stubs.Compte.newBuilder()
                        .setId(compte.getId())
                        .setSolde(compte.getSolde())
                        .setDateCreation(compte.getDateCreation())
                        .setType(TypeCompte.valueOf(compte.getType()))
                        .build())
                .collect(Collectors.toList());
        
        // Construction de la réponse gRPC
        GetAllComptesResponse response = GetAllComptesResponse.newBuilder()
                .addAllComptes(grpcComptes)
                .build();
        
        // Envoi de la réponse au client
        responseObserver.onNext(response);
        // Signalement que la réponse est complète
        responseObserver.onCompleted();
    }
    
    /**
     * Récupère un compte par son identifiant.
     * 
     * Cette méthode est appelée lorsqu'un client gRPC fait une requête CompteById.
     * 
     * @param request La requête contenant l'ID du compte recherché
     * @param responseObserver L'observateur pour envoyer la réponse au client
     */
    @Override
    public void compteById(GetCompteByIdRequest request, StreamObserver<GetCompteByIdResponse> responseObserver) {
        // Récupération du compte par son ID
        Compte compte = compteService.findCompteById(request.getId());
        
        if (compte != null) {
            // Conversion de l'entité JPA en message Protobuf
            ma.projet.grpc.stubs.Compte grpcCompte = ma.projet.grpc.stubs.Compte.newBuilder()
                    .setId(compte.getId())
                    .setSolde(compte.getSolde())
                    .setDateCreation(compte.getDateCreation())
                    .setType(TypeCompte.valueOf(compte.getType()))
                    .build();
            
            // Construction et envoi de la réponse
            GetCompteByIdResponse response = GetCompteByIdResponse.newBuilder()
                    .setCompte(grpcCompte)
                    .build();
            
            responseObserver.onNext(response);
        } else {
            // Si le compte n'est pas trouvé, on envoie une erreur
            responseObserver.onError(
                    io.grpc.Status.NOT_FOUND
                            .withDescription("Compte non trouvé avec l'ID : " + request.getId())
                            .asRuntimeException()
            );
            return; // Important : ne pas appeler onCompleted() après onError()
        }
        
        // Signalement que la réponse est complète
        responseObserver.onCompleted();
    }
    
    /**
     * Calcule les statistiques globales sur les soldes des comptes.
     * 
     * Cette méthode est appelée lorsqu'un client gRPC fait une requête TotalSolde.
     * 
     * @param request La requête gRPC (vide dans ce cas)
     * @param responseObserver L'observateur pour envoyer la réponse au client
     */
    @Override
    public void totalSolde(GetTotalSoldeRequest request, StreamObserver<GetTotalSoldeResponse> responseObserver) {
        // Calcul des statistiques via le service métier
        float[] stats = compteService.calculateSoldeStats();
        
        // Construction du message de statistiques Protobuf
        SoldeStats soldeStats = SoldeStats.newBuilder()
                .setCount((int) stats[0])  // Nombre de comptes
                .setSum(stats[1])          // Somme des soldes
                .setAverage(stats[2])      // Moyenne des soldes
                .build();
        
        // Construction et envoi de la réponse
        GetTotalSoldeResponse response = GetTotalSoldeResponse.newBuilder()
                .setStats(soldeStats)
                .build();
        
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
    
    /**
     * Sauvegarde un nouveau compte dans la base de données.
     * 
     * Cette méthode est appelée lorsqu'un client gRPC fait une requête SaveCompte.
     * 
     * @param request La requête contenant les données du compte à créer
     * @param responseObserver L'observateur pour envoyer la réponse au client
     */
    @Override
    public void saveCompte(SaveCompteRequest request, StreamObserver<SaveCompteResponse> responseObserver) {
        // Extraction des données du compte depuis la requête Protobuf
        CompteRequest compteReq = request.getCompte();
        
        // Création d'une nouvelle entité JPA
        Compte compte = new Compte();
        compte.setSolde(compteReq.getSolde());
        compte.setDateCreation(compteReq.getDateCreation());
        compte.setType(compteReq.getType().name()); // Conversion de l'enum en String
        
        // Sauvegarde du compte dans la base de données
        // L'ID sera généré automatiquement par JPA
        Compte savedCompte = compteService.saveCompte(compte);
        
        // Conversion de l'entité JPA sauvegardée en message Protobuf
        ma.projet.grpc.stubs.Compte grpcCompte = ma.projet.grpc.stubs.Compte.newBuilder()
                .setId(savedCompte.getId())
                .setSolde(savedCompte.getSolde())
                .setDateCreation(savedCompte.getDateCreation())
                .setType(TypeCompte.valueOf(savedCompte.getType()))
                .build();
        
        // Construction et envoi de la réponse
        SaveCompteResponse response = SaveCompteResponse.newBuilder()
                .setCompte(grpcCompte)
                .build();
        
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
