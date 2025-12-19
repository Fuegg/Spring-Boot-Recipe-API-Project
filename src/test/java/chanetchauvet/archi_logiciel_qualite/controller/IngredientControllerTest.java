/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.IngredientService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/**
 * Tests unitaires pour le contrôleur des ingrédients.
 * @since 0.0.1
 */
@WebMvcTest(IngredientController.class)
final class IngredientControllerTest {

    /**
     * Mock MVC pour simuler les requêtes HTTP.
     */
    @Autowired
    private MockMvc mvc;

    /**
     * Service mocké.
     */
    @MockBean
    private IngredientService service;

    @Test
    void shouldGetAllIngredients() throws Exception {
        final Ingredient sucre = new Ingredient("Sucre", "100g");
        Mockito.when(this.service.findAll()).thenReturn(List.of(sucre));
        this.mvc.perform(MockMvcRequestBuilders.get("/api/ingredients"))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(
                MockMvcResultMatchers.jsonPath("$[0].nom").value("Sucre")
            );
    }
}
