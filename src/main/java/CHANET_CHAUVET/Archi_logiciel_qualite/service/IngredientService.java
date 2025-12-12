package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Ingredient;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.IngredientRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class IngredientService {

    private final IngredientRepository repo;

    // Constructeur pour l’injection de dépendances (Mockito peut l’utiliser)
    public IngredientService(IngredientRepository repo) {
        this.repo = repo;
    }

    public List<Ingredient> findAll() {
        return repo.findAll();
    }

    public Ingredient findById(Long id) {
        return repo
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Ingredient non trouvé"));
    }

    public Ingredient save(Ingredient ingredient) {
        return repo.save(ingredient);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
