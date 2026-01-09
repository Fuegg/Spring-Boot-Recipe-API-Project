/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.command.RecetteCommandService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur CQRS pour la modification des recettes.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/recettes")
public final class RecetteCommandController {

    /**
     * Service de gestion des recettes.
     */
    private final RecetteCommandService commandService;

    /**
     * Constructeur avec injection de dépendance.
     * @param commandService Le service des recettes.
     */
    public RecetteCommandController(
        final RecetteCommandService commandService
    ) {
        this.commandService = commandService;
    }

    /**
     * Crée une nouvelle recette.
     * @param recette La recette à créer.
     * @return La recette créée.
     */
    @PostMapping
    public Recette create(@RequestBody final Recette recette) {
        return this.commandService.save(recette);
    }

    /**
     * Met à jour une recette existante.
     * @param id L'identifiant de la recette à mettre à jour.
     * @param recette Les nouvelles données de la recette.
     * @return La recette mise à jour.
     */
    @PutMapping("/{id}")
    public Recette update(
        @PathVariable final Long id,
        @RequestBody final Recette recette
    ) {
        recette.setId(id);
        return this.commandService.save(recette);
    }

    /**
     * Supprime une recette.
     * @param id L'identifiant de la recette à supprimer.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        this.commandService.delete(id);
    }
}
