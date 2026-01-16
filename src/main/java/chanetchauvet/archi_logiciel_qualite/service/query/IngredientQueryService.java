/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.query;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.repository.IngredientRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Service CQRS pour la lecture des ingrédients.
 * Fournit uniquement les opérations de lecture.
 *
 * @since 0.0.1
 */
@Service
public final class IngredientQueryService {

    /**
     * Repository pour accéder aux ingrédients.
     */
    private final IngredientRepository repository;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Repository d'ingrédients.
     */
    public IngredientQueryService(final IngredientRepository repository) {
        this.repository = repository;
    }

    /**
     * Retourne la liste de tous les ingrédients.
     *
     * @return Liste des ingrédients.
     */
    public List<Ingredient> findAll() {
        return this.repository.findAll();
    }

    /**
     * Cherche un ingrédient par son identifiant.
     *
     * @param id Identifiant de l'ingrédient.
     * @return L'ingrédient trouvé.
     * @throws RuntimeException Si l'ingrédient n'existe pas.
     * @checkstyle BracketsStructureCheck (5 lines)
     */
    public Ingredient findById(final Long id) {
        return this.repository.findById(id).orElseThrow(() ->
            new RuntimeException("Ingredient non trouvé")
        );
    }
}
