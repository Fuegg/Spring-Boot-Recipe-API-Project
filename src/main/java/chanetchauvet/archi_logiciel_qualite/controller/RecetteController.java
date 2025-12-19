/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.RecetteService;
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
 * Contrôleur pour la gestion des recettes.
 * @since 0.0.1
 */
@RestController
@RequestMapping("/api/recettes")
public final class RecetteController {

    /**
     * Service de gestion des recettes.
     */
    private final RecetteService service;

    /**
     * Constructeur avec injection de dépendance.
     * @param service Le service des recettes.
     */
    public RecetteController(final RecetteService service) {
        this.service = service;
    }

    /**
     * Récupère la liste de toutes les recettes.
     * @return Une liste de recettes.
     */
    @GetMapping
    public List<Recette> getAll() {
        return this.service.findAll();
    }

    /**
     * Récupère une recette par son identifiant.
     * @param id L'identifiant de la recette.
     * @return La recette correspondante.
     */
    @GetMapping("/{id}")
    public Recette getById(@PathVariable final Long id) {
        return this.service.findById(id);
    }

    /**
     * Crée une nouvelle recette.
     * @param recette La recette à créer.
     * @return La recette créée.
     */
    @PostMapping
    public Recette create(@RequestBody final Recette recette) {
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
        @RequestBody final Recette recette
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
