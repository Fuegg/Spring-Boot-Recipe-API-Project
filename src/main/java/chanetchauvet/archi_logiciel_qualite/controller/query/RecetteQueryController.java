/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.query;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.query.RecetteQueryService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur CQRS pour la lecture des recettes.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/recettes")
public final class RecetteQueryController {

    /**
     * Service de gestion des recettes.
     */
    private final RecetteQueryService queryService;

    /**
     * Constructeur avec injection de dépendance.
     * @param queryService Le service des recettes.
     */
    public RecetteQueryController(final RecetteQueryService queryService) {
        this.queryService = queryService;
    }

    /**
     * Récupère la liste de toutes les recettes.
     * @return Une liste de recettes.
     */
    @GetMapping
    public List<Recette> getAll() {
        return this.queryService.findAll();
    }

    /**
     * Récupère une recette par son identifiant.
     * @param id L'identifiant de la recette.
     * @return La recette correspondante.
     */
    @GetMapping("/{id}")
    public Recette getById(@PathVariable final Long id) {
        return this.queryService.findById(id);
    }
}
