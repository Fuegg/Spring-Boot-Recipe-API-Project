/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.command.RecetteCommandService;
import jakarta.validation.Valid;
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
    private final RecetteCommandService service;

    /**
     * Constructeur avec injection de dépendance.
     * @param service Le service des recettes.
     */
    public RecetteCommandController(final RecetteCommandService service) {
        this.service = service;
    }

    /**
     * Crée une nouvelle recette.
     * @param recette La recette à créer.
     * @return La recette créée.
     */
    @PostMapping
    public Recette create(@RequestBody @Valid final Recette recette) {
        return this.service.save(recette);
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
        @RequestBody @Valid final Recette recette
    ) {
        recette.setId(id);
        return this.service.save(recette);
    }

    /**
     * Supprime une recette.
     * @param id L'identifiant de la recette à supprimer.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id) {
        this.service.delete(id);
    }
}
