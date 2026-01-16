/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.query;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.query.IngredientQueryService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/**
 * Tests unitaires du contrôleur QUERY des ingrédients.
 *
 * @since 0.0.1
 */
@WebMvcTest(IngredientQueryController.class)
final class IngredientQueryControllerTest {

    /**
     * Mock MVC pour simuler les requêtes HTTP.
     */
    @Autowired
    private MockMvc mvc;

    /**
     * Service QUERY mocké.
     */
    @MockBean
    private IngredientQueryService service;

    @Test
    void shouldGetAllIngredients() throws Exception {
        final Ingredient sucre = new Ingredient("Sucre", "100g");
        final Ingredient farine = new Ingredient("Farine", "200g");
        Mockito.when(this.service.findAll()).thenReturn(List.of(sucre, farine));
        this.mvc.perform(
                MockMvcRequestBuilders.get("/api/ingredients").contentType(
                    MediaType.APPLICATION_JSON
                )
            )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(
                MockMvcResultMatchers.jsonPath("$[0].nom").value("Sucre")
            )
            .andExpect(
                MockMvcResultMatchers.jsonPath("$[1].nom").value("Farine")
            );
    }

    @Test
    void shouldGetIngredientById() throws Exception {
        final Ingredient sucre = new Ingredient("Sucre", "100g");
        sucre.setId(1L);
        Mockito.when(this.service.findById(1L)).thenReturn(sucre);
        this.mvc.perform(
                MockMvcRequestBuilders.get("/api/ingredients/1").contentType(
                    MediaType.APPLICATION_JSON
                )
            )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.nom").value("Sucre"))
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.quantite").value("100g")
            );
    }
}
