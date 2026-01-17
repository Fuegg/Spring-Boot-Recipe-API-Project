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

@Entity
@SuppressWarnings("PMD.DataClass")
@AggregateRoot
public final class Recette {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Identity
    // MODIFICATION 1 : On cache l'ID pour le POST (Lecture seule)
    @Schema(
        description = "Identifiant unique de la recette",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @NotBlank(message = "Le nom de la recette ne peut pas être vide")
    @Schema(description = "Nom du plat", example = "Pâtes Carbonara")
    private String nom;

    @Schema(description = "Description courte", example = "La vraie recette")
    private String description;

    @OneToMany(
        mappedBy = "recette",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    // MODIFICATION 2 : On cache la liste pour le POST (Lecture seule)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private List<Ingredient> ingredients;

    // ... (Le reste du fichier : constructeurs, getters, setters ne change pas)

    public Recette() {
        // constructeur vide requis par JPA
    }

    public Recette(final String name) {
        this.nom = name;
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

    public String getDescription() {
        return this.description;
    }

    public void setDescription(final String desc) {
        this.description = desc;
    }

    public List<Ingredient> getIngredients() {
        return this.ingredients;
    }

    public void setIngredients(final List<Ingredient> list) {
        this.ingredients = list;
    }
}
