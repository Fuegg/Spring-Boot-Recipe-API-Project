package chanetchauvet.archi_logiciel_qualite.service;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.repository.IngredientRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Service pour gérer les ingrédients.
 * Fournit les opérations CRUD sur les ingrédients.
 */
@Service
public class IngredientService {

    /**
     * Repository pour accéder aux ingrédients.
     */
    private final IngredientRepository repository;

    /**
     * Constructeur pour l’injection de dépendances.
     *
     * @param repository Repository d'ingrédients
     */
    public IngredientService(final IngredientRepository repository) {
        this.repository = repository;
    }

    /**
     * Retourne la liste de tous les ingrédients.
     *
     * @return liste des ingrédients
     */
    public List<Ingredient> findAll() {
        return this.repository.findAll();
    }

    /**
     * Cherche un ingrédient par son identifiant.
     *
     * @param id Identifiant de l'ingrédient
     * @return l'ingrédient trouvé
     * @throws RuntimeException si l'ingrédient n'existe pas
     */
    public Ingredient findById(final Long id) {
        return this.repository.findById(id).orElseThrow(() ->
            new RuntimeException("Ingredient non trouvé")
        );
    }

    /**
     * Sauvegarde un ingrédient.
     *
     * @param ingredient Ingrédient à sauvegarder
     * @return l'ingrédient sauvegardé
     */
    public Ingredient save(final Ingredient ingredient) {
        return this.repository.save(ingredient);
    }

    /**
     * Supprime un ingrédient par son identifiant.
     *
     * @param id Identifiant de l'ingrédient à supprimer
     */
    public void delete(final Long id) {
        this.repository.deleteById(id);
    }
}
