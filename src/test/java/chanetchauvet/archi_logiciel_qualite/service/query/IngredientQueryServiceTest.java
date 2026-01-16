/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.query;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.repository.IngredientRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Tests unitaires pour le service CQRS de lecture des ingrédients.
 *
 * @since 0.0.1
 */
final class IngredientQueryServiceTest {

    /** Repository mocké. */
    private IngredientRepository repository;

    /** Service à tester. */
    private IngredientQueryService service;

    @BeforeEach
    void setUp() {
        this.repository = Mockito.mock(IngredientRepository.class);
        this.service = new IngredientQueryService(this.repository);
    }

    @Test
    void shouldFindAllIngredients() {
        final Ingredient sucre = new Ingredient("Sucre", "100g");
        final Ingredient farine = new Ingredient("Farine", "200g");

        Mockito.when(this.repository.findAll()).thenReturn(
            List.of(sucre, farine)
        );

        final List<Ingredient> ingredients = this.service.findAll();

        Assertions.assertEquals(
            2,
            ingredients.size(),
            "Il doit y avoir 2 ingrédients"
        );
        Assertions.assertEquals("Sucre", ingredients.get(0).getNom());
        Assertions.assertEquals("Farine", ingredients.get(1).getNom());

        Mockito.verify(this.repository).findAll();
    }

    @Test
    void shouldFindById() {
        final Ingredient sucre = new Ingredient("Sucre", "100g");
        sucre.setId(1L);

        Mockito.when(this.repository.findById(1L)).thenReturn(
            Optional.of(sucre)
        );

        final Ingredient found = this.service.findById(1L);

        Assertions.assertEquals(
            "Sucre",
            found.getNom(),
            "Le nom doit correspondre"
        );
        Assertions.assertEquals(
            "100g",
            found.getQuantite(),
            "La quantité doit correspondre"
        );

        Mockito.verify(this.repository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenNotFound() {
        Mockito.when(this.repository.findById(42L)).thenReturn(
            Optional.empty()
        );

        final RuntimeException thrown = Assertions.assertThrows(
            RuntimeException.class,
            () -> this.service.findById(42L),
            "Doit lancer une exception si l'ingrédient n'existe pas"
        );

        Assertions.assertEquals("Ingredient non trouvé", thrown.getMessage());
        Mockito.verify(this.repository).findById(42L);
    }
}
