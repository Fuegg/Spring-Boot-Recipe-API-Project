/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.query;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Service CQRS pour la lecture des recettes.
 * Fournit uniquement les opérations de lecture.
 *
 * @since 0.0.1
 */
@Service
public final class RecetteQueryService {

    /**
     * Repository pour accéder aux données des recettes.
     */
    private final RecetteRepository repository;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Repository des recettes.
     */
    public RecetteQueryService(final RecetteRepository repository) {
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
     * @param id L'identifiant de la recette.
     * @return La recette correspondante si elle existe.
     * @throws RuntimeException si aucune recette n'est trouvée avec cet identifiant.
     * @checkstyle BracketsStructureCheck (5 lines)
     */
    public Recette findById(final Long id) {
        return this.repository.findById(id).orElseThrow(() ->
            new RuntimeException("Recette non trouvée")
        );
    }
}
