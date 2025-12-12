package CHANET_CHAUVET.Archi_logiciel_qualite.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Ingredient;
import CHANET_CHAUVET.Archi_logiciel_qualite.service.IngredientService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(IngredientController.class)
public class IngredientControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private IngredientService service;

    @Test
    void testGetAll() throws Exception {
        Mockito.when(service.findAll()).thenReturn(
            List.of(new Ingredient("Sucre", "100g"))
        );

        mvc
            .perform(get("/api/ingredients"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nom").value("Sucre"));
    }
}
