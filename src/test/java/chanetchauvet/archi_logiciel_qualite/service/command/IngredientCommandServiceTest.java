/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.command;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.repository.IngredientRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Tests unitaires pour le service CQRS de commande des ingrédients.
 *
 * @since 0.0.1
 */
final class IngredientCommandServiceTest {

    /** Repository mocké. */
    private IngredientRepository repository;

    /** Service à tester. */
    private IngredientCommandService service;

    @BeforeEach
    void setUp() {
        this.repository = Mockito.mock(IngredientRepository.class);
        this.service = new IngredientCommandService(this.repository);
    }

    @Test
    void shouldSaveIngredient() {
        final Ingredient sucre = new Ingredient("Sucre", "100g");
        Mockito.when(this.repository.save(sucre)).thenReturn(sucre);

        final Ingredient saved = this.service.save(sucre);

        Assertions.assertEquals(
            "Sucre",
            saved.getNom(),
            "Le nom doit correspondre"
        );
        Assertions.assertEquals(
            "100g",
            saved.getQuantite(),
            "La quantité doit correspondre"
        );

        Mockito.verify(this.repository).save(sucre);
    }

    @Test
    void shouldDeleteIngredient() {
        final Long id = 1L;

        // Appel de la méthode à tester
        this.service.delete(id);

        // Vérifie que le repository a bien été appelé
        Mockito.verify(this.repository).deleteById(id);
    }
}
