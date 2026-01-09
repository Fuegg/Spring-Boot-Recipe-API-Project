/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.query;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.query.IngredientQueryService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur pour les requêtes (CQRS) sur les ingrédients.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/ingredients")
public final class IngredientQueryController {

    /**
     * Service de gestion des ingrédients.
     */
    private final IngredientQueryService queryService;

    /**
     * Constructeur avec injection de dépendance.
     * @param service Le service des ingrédients.
     */
    public IngredientQueryController(
        final IngredientQueryService queryService
    ) {
        this.queryService = queryService;
    }

    /**
     * Récupère la liste de tous les ingrédients.
     * @return Une liste d'ingrédients.
     */
    @GetMapping
    public List<Ingredient> getAll() {
        return this.queryService.findAll();
    }

    /**
     * Récupère un ingrédient par son identifiant.
     * @param id L'identifiant de l'ingrédient.
     * @return L'ingrédient correspondant.
     */
    @GetMapping("/{id}")
    public Ingredient getById(@PathVariable final Long id) {
        return this.queryService.findById(id);
    }
}
