/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import chanetchauvet.archi_logiciel_qualite.service.command.IngredientCommandService;
import com.fasterxml.jackson.databind.ObjectMapper;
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
 * Tests unitaires du contrôleur COMMAND des ingrédients.
 *
 * @since 0.0.1
 */
@WebMvcTest(IngredientCommandController.class)
final class IngredientCommandControllerTest {

    /**
     * Mock MVC pour simuler les requêtes HTTP.
     */
    @Autowired
    private MockMvc mvc;

    /**
     * Service COMMAND mocké.
     */
    @MockBean
    private IngredientCommandService service;

    /**
     * Mapper JSON.
     */
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void shouldCreateIngredient() throws Exception {
        final Ingredient ingredient = new Ingredient("Sucre", "100g");
        Mockito.when(this.service.save(Mockito.any())).thenReturn(ingredient);
        this.mvc.perform(
            MockMvcRequestBuilders.post("/api/ingredients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(this.mapper.writeValueAsString(ingredient))
        ).andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldUpdateIngredient() throws Exception {
        final Ingredient ingredient = new Ingredient("Farine", "200g");
        Mockito.when(this.service.save(Mockito.any())).thenReturn(ingredient);
        this.mvc.perform(
            MockMvcRequestBuilders.put("/api/ingredients/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(this.mapper.writeValueAsString(ingredient))
        ).andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldDeleteIngredient() throws Exception {
        this.mvc.perform(
            MockMvcRequestBuilders.delete("/api/ingredients/1")
        ).andExpect(MockMvcResultMatchers.status().isOk());
        Mockito.verify(this.service).delete(1L);
    }
}
