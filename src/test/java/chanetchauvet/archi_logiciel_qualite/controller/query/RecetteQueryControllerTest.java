/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller.query;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.query.RecetteQueryService;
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
 * Tests unitaires pour le contrôleur CQRS de lecture des recettes.
 *
 * @since 0.0.1
 */
@WebMvcTest(RecetteQueryController.class)
final class RecetteQueryControllerTest {

    /** Mock MVC pour simuler les requêtes HTTP. */
    @Autowired
    private MockMvc mvc;

    /** Service QUERY mocké. */
    @MockBean
    private RecetteQueryService service;

    @Test
    void shouldGetAllRecettes() throws Exception {
        final Recette tarte = new Recette("Tarte");
        final Recette pizza = new Recette("Pizza");

        Mockito.when(this.service.findAll()).thenReturn(List.of(tarte, pizza));

        this.mvc.perform(MockMvcRequestBuilders.get("/api/recettes"))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(
                MockMvcResultMatchers.jsonPath("$[0].nom").value("Tarte")
            )
            .andExpect(
                MockMvcResultMatchers.jsonPath("$[1].nom").value("Pizza")
            );
    }

    @Test
    void shouldGetRecetteById() throws Exception {
        final Recette tarte = new Recette("Tarte");
        tarte.setId(1L);

        Mockito.when(this.service.findById(1L)).thenReturn(tarte);

        this.mvc.perform(MockMvcRequestBuilders.get("/api/recettes/1"))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$.nom").value("Tarte"));
    }
}
