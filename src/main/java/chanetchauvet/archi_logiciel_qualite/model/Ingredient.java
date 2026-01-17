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
    // MODIF 1 : On cache l'ID pour la création (POST)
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
    @Schema(
        description = "Lien vers la recette parente",
        type = "object",
        example = "{\"id\": 1}"
    )
    private Recette recette;

    public Ingredient() {
        // Constructeur vide requis par JPA
    }

    public Ingredient(final String name, final String amount) {
        this.nom = name;
        this.quantite = amount;
    }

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
}
