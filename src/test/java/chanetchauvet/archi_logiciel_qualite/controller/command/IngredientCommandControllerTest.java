/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
            post("/api/ingredients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(this.mapper.writeValueAsString(ingredient))
        ).andExpect(status().isOk());
    }

    @Test
    void shouldUpdateIngredient() throws Exception {
        final Ingredient ingredient = new Ingredient("Farine", "200g");
        Mockito.when(this.service.save(Mockito.any())).thenReturn(ingredient);
        this.mvc.perform(
            put("/api/ingredients/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(this.mapper.writeValueAsString(ingredient))
        ).andExpect(status().isOk());
    }

    @Test
    void shouldDeleteIngredient() throws Exception {
        this.mvc.perform(delete("/api/ingredients/1")).andExpect(
            status().isOk()
        );

        Mockito.verify(this.service).delete(1L);
    }
}
