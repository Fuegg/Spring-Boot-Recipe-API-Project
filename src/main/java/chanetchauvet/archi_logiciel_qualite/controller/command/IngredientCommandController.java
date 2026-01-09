/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.command.IngredientCommandService;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur pour les commandes (CQRS) sur les ingrédients.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/ingredients")
public final class IngredientCommandController {

    private final IngredientCommandService commandService;

    public IngredientCommandController(
        final IngredientCommandService commandService
    ) {
        this.commandService = commandService;
    }

    /**
     * Crée un nouvel ingrédient.
     * @param ingredient L'ingrédient à créer.
     * @return L'ingrédient créé.
     */
    @PostMapping
    public Ingredient create(@RequestBody final Ingredient ingredient) {
        return this.commandService.save(ingredient);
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
        return this.commandService.save(ingredient);
    }

    /**
     * Supprime un ingrédient.
     * @param id L'identifiant de l'ingrédient à supprimer.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        this.commandService.delete(id);
    }
}
