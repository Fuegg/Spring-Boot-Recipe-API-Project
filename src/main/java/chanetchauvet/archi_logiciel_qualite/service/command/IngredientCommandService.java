/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.command;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.repository.IngredientRepository;
import org.springframework.stereotype.Service;

/**
 * Service CQRS pour la modification des ingrédients.
 * Fournit uniquement les opérations de création, mise à jour et suppression.
 *
 * @since 0.0.1
 */
@Service
public final class IngredientCommandService {

    /**
     * Repository pour accéder aux ingrédients.
     */
    private final IngredientRepository repository;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Repository d'ingrédients.
     */
    public IngredientCommandService(final IngredientRepository repository) {
        this.repository = repository;
    }

    /**
     * Sauvegarde un ingrédient.
     *
     * @param ingredient Ingrédient à sauvegarder.
     * @return L'ingrédient sauvegardé.
     */
    public Ingredient save(final Ingredient ingredient) {
        return this.repository.save(ingredient);
    }

    /**
     * Supprime un ingrédient par son identifiant.
     *
     * @param id Identifiant de l'ingrédient à supprimer.
     */
    public void delete(final Long id) {
        this.repository.deleteById(id);
    }
}
