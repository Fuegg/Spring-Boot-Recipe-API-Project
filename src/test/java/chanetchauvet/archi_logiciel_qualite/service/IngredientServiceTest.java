/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.repository.IngredientRepository;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Tests unitaires pour le service IngredientService.
 * @since 0.0.1
 */
final class IngredientServiceTest {

    /**
     * Repository mocké.
     */
    private final IngredientRepository repo = Mockito.mock(
        IngredientRepository.class
    );

    /**
     * Service à tester.
     */
    private final IngredientService service = new IngredientService(this.repo);

    @Test
    void shouldSave() {
        final Ingredient ingredient = new Ingredient("Sucre", "100g");
        Mockito.when(this.repo.save(ingredient)).thenReturn(ingredient);
        final Ingredient saved = this.service.save(ingredient);
        Assertions.assertEquals(
            "Sucre",
            saved.getNom(),
            "Le nom de l'ingrédient est incorrect"
        );
    }

    @Test
    void shouldFindById() {
        final Ingredient ingredient = new Ingredient("Farine", "200g");
        ingredient.setId(1L);
        Mockito.when(this.repo.findById(1L)).thenReturn(
            Optional.of(ingredient)
        );
        final Ingredient found = this.service.findById(1L);
        Assertions.assertEquals(
            "200g",
            found.getQuantite(),
            "La quantité est incorrecte"
        );
    }

    @Test
    void shouldDelete() {
        this.service.delete(1L);
        Mockito.verify(this.repo).deleteById(1L);
    }
}
