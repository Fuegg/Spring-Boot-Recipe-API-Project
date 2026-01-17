/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.command.RecetteCommandService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/**
 * Tests unitaires pour le contrôleur CQRS des recettes.
 *
 * @since 0.0.1
 */
/*
 * @checkstyle CascadeIndentationCheck (100 lines)
 */
@WebMvcTest(RecetteCommandController.class)
final class RecetteCommandControllerTest {

    /** Mock MVC pour simuler les requêtes HTTP. */
    @Autowired
    private MockMvc mvc;

    /** Service mocké. */
    @MockBean
    private RecetteCommandService service;

    /** Mapper JSON pour convertir objets en JSON. */
    @Autowired
    private ObjectMapper mapper;

    @Test
    void shouldCreateRecette() throws Exception {
        final Recette tarte = new Recette("Tarte");
        tarte.setId(1L);
        Mockito.when(this.service.save(Mockito.any(Recette.class))).thenReturn(
            tarte
        );
        this.mvc.perform(
                MockMvcRequestBuilders.post("/api/recettes")
                    .contentType("application/json")
                    .content(
                        this.mapper.writeValueAsString(new Recette("Tarte"))
                    )
            )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$.nom").value("Tarte"));
    }

    @Test
    void shouldUpdateRecette() throws Exception {
        final Recette pizza = new Recette("Pizza");
        pizza.setId(2L);

        Mockito.when(
            this.service.patch(Mockito.eq(2L), Mockito.any(Recette.class))
        ).thenReturn(pizza);

        this.mvc.perform(
                MockMvcRequestBuilders.patch("/api/recettes/2")
                    .contentType("application/json")
                    .content(
                        this.mapper.writeValueAsString(new Recette("Pizza"))
                    )
            )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(2))
            .andExpect(MockMvcResultMatchers.jsonPath("$.nom").value("Pizza"));
    }

    @Test
    void shouldDeleteRecette() throws Exception {
        this.mvc.perform(
            MockMvcRequestBuilders.delete("/api/recettes/3")
        ).andExpect(MockMvcResultMatchers.status().isOk());
        Mockito.verify(this.service).delete(3L);
    }
}
