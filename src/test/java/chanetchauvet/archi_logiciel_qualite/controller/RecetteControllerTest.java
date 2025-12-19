/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.controller;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.RecetteService;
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
 * Tests unitaires pour le contrôleur des recettes.
 * @since 0.0.1
 */
@WebMvcTest(RecetteController.class)
final class RecetteControllerTest {

    /**
     * Mock MVC pour simuler les requêtes HTTP.
     */
    @Autowired
    private MockMvc mvc;

    /**
     * Service mocké.
     */
    @MockBean
    private RecetteService service;

    @Test
    void shouldGetAllRecettes() throws Exception {
        final Recette tarte = new Recette("Tarte");
        final Recette pizza = new Recette("Pizza");
        Mockito.when(this.service.findAll()).thenReturn(List.of(tarte, pizza));
        this.mvc.perform(MockMvcRequestBuilders.get("/api/recettes"))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(
                MockMvcResultMatchers.jsonPath("$[0].nom").value("Tarte")
            );
    }
}
