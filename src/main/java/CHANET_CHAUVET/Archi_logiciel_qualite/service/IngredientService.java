package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Ingredient;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.IngredientRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> findAll() {
        return ingredientRepository.findAll();
    }

    public Ingredient findById(Long id) {
        return ingredientRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Ingrédient non trouvé"));
    }

    public Ingredient create(Ingredient ingredient) {
        return ingredientRepository.save(ingredient);
    }

    public Ingredient update(Long id, Ingredient ingredient) {
        Ingredient existing = findById(id);
        existing.setNom(ingredient.getNom());
        existing.setQuantite(ingredient.getQuantite());
        return ingredientRepository.save(existing);
    }

    public void delete(Long id) {
        ingredientRepository.deleteById(id);
    }
}
