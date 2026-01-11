package ma.projet.grpc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

/**
 * Entité JPA représentant un compte bancaire dans la base de données.
 * Cette classe est mappée à la table "compte" dans la base de données H2.
 */
@Entity
public class Compte {
    
    /**
     * Identifiant unique du compte.
     * Généré automatiquement par la base de données.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(length = 36)
    private String id;
    
    /**
     * Solde du compte bancaire.
     */
    private float solde;
    
    /**
     * Date de création du compte.
     * Stockée sous forme de chaîne de caractères.
     */
    private String dateCreation;
    
    /**
     * Type de compte (COURANT ou EPARGNE).
     * Stocké sous forme de chaîne de caractères.
     */
    private String type;
    
    // Constructeurs
    
    /**
     * Constructeur par défaut requis par JPA.
     */
    public Compte() {
    }
    
    /**
     * Constructeur avec paramètres pour créer un compte.
     * 
     * @param solde Solde initial du compte
     * @param dateCreation Date de création
     * @param type Type de compte (COURANT ou EPARGNE)
     */
    public Compte(float solde, String dateCreation, String type) {
        this.solde = solde;
        this.dateCreation = dateCreation;
        this.type = type;
    }
    
    // Getters et Setters
    
    /**
     * Retourne l'identifiant unique du compte.
     * 
     * @return L'identifiant du compte
     */
    public String getId() {
        return id;
    }
    
    /**
     * Définit l'identifiant du compte.
     * 
     * @param id L'identifiant à définir
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Retourne le solde du compte.
     * 
     * @return Le solde actuel
     */
    public float getSolde() {
        return solde;
    }
    
    /**
     * Définit le solde du compte.
     * 
     * @param solde Le solde à définir
     */
    public void setSolde(float solde) {
        this.solde = solde;
    }
    
    /**
     * Retourne la date de création du compte.
     * 
     * @return La date de création
     */
    public String getDateCreation() {
        return dateCreation;
    }
    
    /**
     * Définit la date de création du compte.
     * 
     * @param dateCreation La date de création à définir
     */
    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    /**
     * Retourne le type de compte.
     * 
     * @return Le type de compte (COURANT ou EPARGNE)
     */
    public String getType() {
        return type;
    }
    
    /**
     * Définit le type de compte.
     * 
     * @param type Le type de compte à définir
     */
    public void setType(String type) {
        this.type = type;
    }
    
    /**
     * Retourne une représentation textuelle du compte.
     * 
     * @return Une chaîne représentant le compte
     */
    @Override
    public String toString() {
        return "Compte{" +
                "id='" + id + '\'' +
                ", solde=" + solde +
                ", dateCreation='" + dateCreation + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
