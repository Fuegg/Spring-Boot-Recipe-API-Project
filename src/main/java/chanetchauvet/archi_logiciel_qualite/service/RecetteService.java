/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Service pour gérer les opérations liées aux Recettes.
 * Il encapsule la logique métier et l'accès au repository.
 *
 * @since 0.0.1
 */
@Service
public final class RecetteService {

    /**
     * Repository pour accéder aux données des recettes.
     */
    private final RecetteRepository repository;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Le repository des recettes.
     */
    public RecetteService(final RecetteRepository repository) {
        this.repository = repository;
    }

    /**
     * Retourne toutes les recettes.
     *
     * @return Liste de toutes les recettes.
     */
    public List<Recette> findAll() {
        return this.repository.findAll();
    }

    /**
     * Recherche une recette par son identifiant.
     *
     * @param id Identifiant de la recette.
     * @return La recette trouvée.
     * @throws RuntimeException Si la recette n'existe pas.
     */
    // @checkstyle BracketsStructureCheck (5 lines)
    public Recette findById(final Long id) {
        return this.repository.findById(id).orElseThrow(() ->
            new RuntimeException("Recette non trouvée")
        );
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
