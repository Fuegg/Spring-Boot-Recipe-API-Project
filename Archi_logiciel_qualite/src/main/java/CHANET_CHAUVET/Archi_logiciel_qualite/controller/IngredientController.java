package CHANET_CHAUVET.Archi_logiciel_qualite.controller;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Ingredient;
import CHANET_CHAUVET.Archi_logiciel_qualite.service.IngredientService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {

    @Autowired
    private IngredientService ingredientService;

    // Récupérer tous les ingrédients
    @GetMapping
    public List<Ingredient> getAll() {
        return ingredientService.findAll();
    }

    // Récupérer un ingrédient par ID
    @GetMapping("/{id}")
    public Ingredient getById(@PathVariable Long id) {
        return ingredientService.findById(id);
    }

    // Créer un nouvel ingrédient
    @PostMapping
    public Ingredient create(@RequestBody Ingredient ingredient) {
        return ingredientService.save(ingredient);
    }

    // Mettre à jour un ingrédient existant
    @PutMapping("/{id}")
    public Ingredient update(
        @PathVariable Long id,
        @RequestBody Ingredient ingredient
    ) {
        ingredient.setId(id);
        return ingredientService.save(ingredient);
    }

    // Supprimer un ingrédient
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ingredientService.delete(id);
    }
}
