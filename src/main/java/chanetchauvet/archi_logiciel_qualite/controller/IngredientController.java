/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.IngredientService;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur pour la gestion des ingrédients.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/ingredients")
public final class IngredientController {

    /**
     * Service de gestion des ingrédients.
     */
    private final IngredientService service;

    /**
     * Constructeur avec injection de dépendance.
     * @param service Le service des ingrédients.
     */
    public IngredientController(final IngredientService service) {
        this.service = service;
    }

    /**
     * Récupère la liste de tous les ingrédients.
     * @return Une liste d'ingrédients.
     */
    @GetMapping
    public List<Ingredient> getAll() {
        return this.service.findAll();
    }

    /**
     * Récupère un ingrédient par son identifiant.
     * @param id L'identifiant de l'ingrédient.
     * @return L'ingrédient correspondant.
     */
    @GetMapping("/{id}")
    public Ingredient getById(@PathVariable final Long id) {
        return this.service.findById(id);
    }

    /**
     * Crée un nouvel ingrédient.
     * @param ingredient L'ingrédient à créer.
     * @return L'ingrédient créé.
     */
    @PostMapping
    public Ingredient create(@RequestBody final Ingredient ingredient) {
        return this.service.save(ingredient);
    }

    /**
     * Met à jour un ingrédient existant.
     * @param id L'identifiant de l'ingrédient à mettre à jour.
     * @param ingredient Les nouvelles données de l'ingrédient.
     * @return L'ingrédient mis à jour.
     */
    @PutMapping("/{id}")
    public Ingredient update(
        @PathVariable final Long id,
        @RequestBody final Ingredient ingredient
    ) {
        ingredient.setId(id);
        return this.service.save(ingredient);
    }

    /**
     * Supprime un ingrédient.
     * @param id L'identifiant de l'ingrédient à supprimer.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        this.service.delete(id);
    }
}
