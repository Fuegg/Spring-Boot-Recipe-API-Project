package CHANET_CHAUVET.Archi_logiciel_qualite.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Recette;
import CHANET_CHAUVET.Archi_logiciel_qualite.service.RecetteService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RecetteController.class)
public class RecetteControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    RecetteService service;

    @Test
    void testGetAll() throws Exception {
        Mockito.when(service.findAll()).thenReturn(
            List.of(new Recette("Tarte"), new Recette("Pizza"))
        );

        mvc
            .perform(get("/api/recettes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nom").value("Tarte"));
    }
}
