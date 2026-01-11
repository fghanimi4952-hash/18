package ma.projet.grpc.repositories;

import ma.projet.grpc.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository pour la gestion des comptes bancaires.
 * Cette interface étend JpaRepository pour bénéficier des opérations CRUD de base.
 * 
 * Spring Data JPA génère automatiquement l'implémentation de cette interface,
 * ce qui évite d'avoir à écrire le code d'accès aux données.
 * 
 * @param <Compte> L'entité gérée (Compte)
 * @param <String> Le type de l'identifiant (String)
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, String> {
    
    // Les méthodes de base sont déjà disponibles via JpaRepository :
    // - findAll() : Récupère tous les comptes
    // - findById(String id) : Récupère un compte par son ID
    // - save(Compte compte) : Sauvegarde un compte (création ou mise à jour)
    // - deleteById(String id) : Supprime un compte par son ID
    // - count() : Compte le nombre de comptes
    // etc.
    
    // Si nécessaire, on peut ajouter des méthodes personnalisées ici.
    // Spring Data JPA générera automatiquement l'implémentation basée sur le nom de la méthode.
    // Exemples :
    // List<Compte> findByType(String type);
    // List<Compte> findBySoldeGreaterThan(float solde);
}
