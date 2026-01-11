package ma.projet.grpc.services;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service métier pour la gestion des comptes bancaires.
 * Cette couche Service encapsule la logique métier et fait le lien entre
 * le contrôleur gRPC et le repository.
 * 
 * L'annotation @Service indique à Spring que cette classe est un service
 * et doit être gérée par le conteneur IoC de Spring.
 */
@Service
public class CompteService {
    
    /**
     * Repository pour accéder aux données des comptes.
     * Injecté automatiquement par Spring via le constructeur.
     */
    private final CompteRepository compteRepository;
    
    /**
     * Constructeur avec injection de dépendance.
     * Spring injecte automatiquement le CompteRepository.
     * 
     * @param compteRepository Le repository des comptes
     */
    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }
    
    /**
     * Récupère tous les comptes de la base de données.
     * 
     * @return Une liste de tous les comptes
     */
    public List<Compte> findAllComptes() {
        return compteRepository.findAll();
    }
    
    /**
     * Récupère un compte par son identifiant.
     * 
     * @param id L'identifiant du compte recherché
     * @return Le compte trouvé, ou null si aucun compte n'existe avec cet ID
     */
    public Compte findCompteById(String id) {
        return compteRepository.findById(id).orElse(null);
    }
    
    /**
     * Sauvegarde un compte dans la base de données.
     * Si le compte a un ID existant, il sera mis à jour.
     * Si le compte n'a pas d'ID, un nouveau compte sera créé.
     * 
     * @param compte Le compte à sauvegarder
     * @return Le compte sauvegardé avec son ID généré
     */
    public Compte saveCompte(Compte compte) {
        return compteRepository.save(compte);
    }
    
    /**
     * Calcule les statistiques globales sur les soldes des comptes.
     * 
     * @return Un tableau de 3 éléments : [nombre, somme, moyenne]
     */
    public float[] calculateSoldeStats() {
        List<Compte> comptes = compteRepository.findAll();
        int count = comptes.size();
        float sum = 0;
        
        // Calcul de la somme des soldes
        for (Compte compte : comptes) {
            sum += compte.getSolde();
        }
        
        // Calcul de la moyenne
        float average = count > 0 ? sum / count : 0;
        
        return new float[]{count, sum, average};
    }
}
