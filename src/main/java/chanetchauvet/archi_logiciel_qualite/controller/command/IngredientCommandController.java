/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.command.IngredientCommandService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur pour les commandes (CQRS) sur les ingrédients.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/ingredients")
public final class IngredientCommandController {

    /** Service CQRS pour gérer les opérations sur les ingrédients. */
    private final IngredientCommandService service;

    /**
     * Constructeur avec injection de dépendance.
     *
     * @param service Le service command pour les ingrédients.
     */
    public IngredientCommandController(final IngredientCommandService service) {
        this.service = service;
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
