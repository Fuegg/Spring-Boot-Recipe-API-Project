/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import org.jmolecules.ddd.annotation.AggregateRoot;
import org.jmolecules.ddd.annotation.Identity;

/**
 * Représente une recette de cuisine.
 *
 * @since 0.0.1
 */
@Entity
@SuppressWarnings("PMD.DataClass")
@AggregateRoot
public final class Recette {

    /**
     * Identifiant unique de la recette.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Identity
    @Schema(
        description = "Identifiant unique de la recette",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    /**
     * Nom de la recette.
     */
    @NotBlank(message = "Le nom de la recette ne peut pas être vide")
    @Schema(description = "Nom du plat", example = "Pâtes Carbonara")
    private String nom;

    /**
     * Description détaillée de la recette.
     */
    @Schema(description = "Description courte", example = "La vraie recette")
    private String description;

    /**
     * Liste des ingrédients composants la recette.
     */
    @OneToMany(
        mappedBy = "recette",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private List<Ingredient> ingredients;

    /**
     * Constructeur vide requis par JPA.
     */
    public Recette() {
        // constructeur vide requis par JPA
    }

    /**
     * Constructeur avec nom.
     * @param name Le nom de la recette.
     */
    public Recette(final String name) {
        this.nom = name;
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
     * Récupère la description.
     * @return La description.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Modifie la description.
     * @param desc La nouvelle description.
     */
    public void setDescription(final String desc) {
        this.description = desc;
    }

    /**
     * Récupère la liste des ingrédients.
     * @return La liste des ingrédients.
     */
    public List<Ingredient> getIngredients() {
        return this.ingredients;
    }

    /**
     * Modifie la liste des ingrédients.
     * @param list La nouvelle liste d'ingrédients.
     */
    public void setIngredients(final List<Ingredient> list) {
        this.ingredients = list;
    }
}
