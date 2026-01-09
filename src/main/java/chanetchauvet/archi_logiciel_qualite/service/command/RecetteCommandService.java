/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import org.springframework.stereotype.Service;

/**
 * Service CQRS pour la modification des recettes.
 * Fournit uniquement les opérations de création, mise à jour et suppression.
 *
 * @since 0.0.1
 */
@Service
public final class RecetteCommandService {

    /**
     * Repository pour accéder aux données des recettes.
     */
    private final RecetteRepository repository;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Repository des recettes.
     */
    public RecetteCommandService(final RecetteRepository repository) {
        this.repository = repository;
    }

    /**
     * Sauvegarde ou met à jour une recette.
     *
     * @param recette La recette à sauvegarder.
     * @return La recette sauvegardée.
     */
    public Recette save(final Recette recette) {
        return this.repository.save(recette);
    }

    /**
     * Supprime une recette par son identifiant.
     *
     * @param id Identifiant de la recette à supprimer.
     */
    public void delete(final Long id) {
        this.repository.deleteById(id);
    }
}
