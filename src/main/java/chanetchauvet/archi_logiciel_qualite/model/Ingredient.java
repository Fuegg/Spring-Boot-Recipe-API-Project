/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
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
 *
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
    @Schema(
        description = "Identifiant de l'ingrédient",
        example = "10",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    /**
     * Nom de l'ingrédient.
     */
    @Schema(description = "Nom de l'ingrédient", example = "Guanciale")
    private String nom;

    /**
     * Quantité nécessaire pour la recette.
     */
    @Schema(description = "Quantité nécessaire", example = "150g")
    private String quantite;

    /**
     * La recette à laquelle cet ingrédient appartient.
     */
    @ManyToOne
    @JoinColumn(name = "recette_id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Schema(
        description = "Lien vers la recette parente",
        implementation = RecetteId.class
    )
    private Recette recette;

    /**
     * Constructeur vide par défaut.
     */
    public Ingredient() {
        // Constructeur vide
    }

    /**
     * Constructeur avec paramètres.
     *
     * @param name Nom de l'ingrédient.
     * @param amount Quantité de l'ingrédient.
     */
    public Ingredient(final String name, final String amount) {
        this.nom = name;
        this.quantite = amount;
    }

    // --- GETTERS ET SETTERS ---

    /**
     * Récupère l'identifiant.
     * @return L'identifiant.
     */
    public Long getId() {
        return this.id;
    }

    /**
     * Définit l'identifiant.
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
     * Définit le nom.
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
     * Définit la quantité.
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
     * Définit la recette associée.
     * @param recipe La nouvelle recette.
     */
    public void setRecette(final Recette recipe) {
        this.recette = recipe;
    }

    // --- CLASSE INTERNE POUR SWAGGER ---

    /**
     * Modèle simplifié utilisé uniquement pour la doc Swagger (POST).
     * Permet d'afficher {"id": 1} même si Recette.id est en ReadOnly.
     *
     * @since 0.0.1
     */
    @Schema(description = "Référence à une recette existante")
    private static final class RecetteId {

        /**
         * L'identifiant de la recette.
         */
        @Schema(description = "L'identifiant de la recette", example = "1")
        private Long id;

        /**
         * Récupère l'identifiant de la recette.
         * @return L'identifiant.
         */
        public Long getId() {
            return this.id;
        }

        /**
         * Définit l'identifiant de la recette.
         * @param identifier L'identifiant (renommé pour HiddenFieldCheck).
         */
        public void setId(final Long identifier) {
            this.id = identifier;
        }
    }
}
