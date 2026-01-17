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

@Entity
@SuppressWarnings("PMD.DataClass")
@AggregateRoot
public final class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Identity
    @Schema(
        description = "Identifiant de l'ingrédient",
        example = "10",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @Schema(description = "Nom de l'ingrédient", example = "Guanciale")
    private String nom;

    @Schema(description = "Quantité nécessaire", example = "150g")
    private String quantite;

    /**
     * La recette à laquelle cet ingrédient appartient.
     */
    @ManyToOne
    @JoinColumn(name = "recette_id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    // --- C'EST ICI QUE LA MAGIE OPÈRE ---
    @Schema(
        description = "Lien vers la recette parente",
        implementation = RecetteId.class // On force l'utilisation de la classe simplifiée ci-dessous
    )
    private Recette recette;

    public Ingredient() {
        // Constructeur vide
    }

    public Ingredient(final String name, final String amount) {
        this.nom = name;
        this.quantite = amount;
    }

    // --- GETTERS ET SETTERS ---
    public Long getId() {
        return this.id;
    }

    public void setId(final Long identifier) {
        this.id = identifier;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(final String name) {
        this.nom = name;
    }

    public String getQuantite() {
        return this.quantite;
    }

    public void setQuantite(final String amount) {
        this.quantite = amount;
    }

    public Recette getRecette() {
        return this.recette;
    }

    public void setRecette(final Recette recipe) {
        this.recette = recipe;
    }

    // --- CLASSE INTERNE POUR SWAGGER ---
    /**
     * Modèle simplifié utilisé uniquement pour la doc Swagger (POST).
     * Permet d'afficher {"id": 1} même si Recette.id est en ReadOnly.
     */
    @Schema(description = "Référence à une recette existante")
    private static class RecetteId {

        @Schema(description = "L'identifiant de la recette", example = "1")
        public Long id;
    }
}
