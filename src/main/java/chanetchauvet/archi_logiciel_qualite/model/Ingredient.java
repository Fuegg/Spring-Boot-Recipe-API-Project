/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import org.jmolecules.ddd.annotation.AggregateRoot;
import org.jmolecules.ddd.annotation.Identity;

/**
 * Représente un ingrédient composant une recette.
 * @since 0.0.1
 */
@Entity
@SuppressWarnings("PMD.DataClass")
@AggregateRoot
public final class Ingredient {

    /**
     * Identifiant unique de l'ingrédient.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Identity
    private Long id;

    /**
     * Nom de l'ingrédient.
     */
    private String nom;

    /**
     * Quantité de l'ingrédient.
     */
    private String quantite;

    /**
     * La recette à laquelle cet ingrédient appartient.
     */
    @ManyToOne
    @JoinColumn(name = "recette_id")
    private Recette recette;

    /**
     * Constructeur vide requis par JPA.
     */
    public Ingredient() {
        // Constructeur vide requis par JPA
    }

    /**
     * Constructeur complet.
     * @param name Le nom de l'ingrédient.
     * @param amount La quantité nécessaire.
     */
    public Ingredient(final String name, final String amount) {
        this.nom = name;
        this.quantite = amount;
    }

    /**
     * Récupère l'identifiant.
     * @return L'identifiant.
     */
    public Long getId() {
        return this.id;
    }

    /**
     * Modifie l'identifiant.
     * @param identifier Le nouvel identifiant.
     */
    public void setId(final Long identifier) {
        this.id = identifier;
    }

    /**
     * Récupère le nom.
     * @return Le nom.
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Modifie le nom.
     * @param name Le nouveau nom.
     */
    public void setNom(final String name) {
        this.nom = name;
    }

    /**
     * Récupère la quantité.
     * @return La quantité.
     */
    public String getQuantite() {
        return this.quantite;
    }

    /**
     * Modifie la quantité.
     * @param amount La nouvelle quantité.
     */
    public void setQuantite(final String amount) {
        this.quantite = amount;
    }

    /**
     * Récupère la recette associée.
     * @return La recette.
     */
    public Recette getRecette() {
        return this.recette;
    }

    /**
     * Associe une recette à l'ingrédient.
     * @param recipe La recette associée.
     */
    public void setRecette(final Recette recipe) {
        this.recette = recipe;
    }
}
