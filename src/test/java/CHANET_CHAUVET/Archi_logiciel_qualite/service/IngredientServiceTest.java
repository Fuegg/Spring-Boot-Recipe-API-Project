package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import static org.assertj.core.api.Assertions.assertThat;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Ingredient;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.IngredientRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class IngredientServiceTest {

    private final IngredientRepository repo = Mockito.mock(
        IngredientRepository.class
    );
    private final IngredientService service = new IngredientService(repo);

    @Test
    void testSave() {
        Ingredient ing = new Ingredient("Sucre", "100g");
        Mockito.when(repo.save(ing)).thenReturn(ing);

        Ingredient saved = service.save(ing);

        assertThat(saved.getNom()).isEqualTo("Sucre");
    }

    @Test
    void testFindById() {
        Ingredient ing = new Ingredient("Farine", "200g");
        ing.setId(1L);

        Mockito.when(repo.findById(1L)).thenReturn(Optional.of(ing));

        Ingredient found = service.findById(1L);

        assertThat(found.getQuantite()).isEqualTo("200g");
    }

    @Test
    void testDelete() {
        service.delete(1L);
        Mockito.verify(repo).deleteById(1L);
    }
}
