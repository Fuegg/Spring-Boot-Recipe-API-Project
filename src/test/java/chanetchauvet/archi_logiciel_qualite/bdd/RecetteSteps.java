/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.bdd;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/**
 * Définition des étapes (Steps) pour les tests Cucumber.
 *
 * @since 0.0.1
 */
@CucumberContextConfiguration
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext
@EmbeddedKafka(
    partitions = 1,
    topics = "recette-topic",
    bootstrapServersProperty = "spring.kafka.bootstrap-servers"
)
public class RecetteSteps {

    /** Client HTTP simulé. */
    @Autowired
    private MockMvc mvc;

    /** Mapper JSON. */
    @Autowired
    private ObjectMapper mapper;

    /** Résultat de la dernière requête. */
    private ResultActions result;

    /**
     * Vérifie que le contexte est chargé.
     */
    @Given("l'application est démarrée")
    public void applicationDemarree() {
        if (this.mvc == null) {
            throw new IllegalStateException("MockMvc n'est pas initialisé");
        }
    }

    /**
     * Tente de créer une recette.
     * @param nom Nom de la recette.
     * @throws Exception Si erreur technique.
     */
    @When("je tente de créer une recette nommée {string}")
    public void jeCreeUneRecette(final String nom) throws Exception {
        final Recette recette = new Recette(nom);
        this.result = this.mvc.perform(
            MockMvcRequestBuilders.post("/api/recettes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(this.mapper.writeValueAsString(recette))
        );
    }

    /**
     * Vérifie le statut HTTP 200 OK.
     * @throws Exception Si échec assertion.
     */
    @Then("la réponse doit être un succès")
    public void laReponseEstSucces() throws Exception {
        this.result.andExpect(MockMvcResultMatchers.status().isOk());
    }

    /**
     * Vérifie le statut HTTP 400 Bad Request.
     * @throws Exception Si échec assertion.
     */
    @Then("la réponse doit être une erreur client")
    public void laReponseEstErreurClient() throws Exception {
        this.result.andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    /**
     * Vérifie le contenu JSON de la réponse.
     * @param nom Le nom attendu.
     * @throws Exception Si échec assertion.
     */
    @Then("la recette créée doit avoir le nom {string}")
    public void laRecetteADesIngredients(final String nom) throws Exception {
        this.result.andExpect(
            MockMvcResultMatchers.jsonPath("$.nom").value(nom)
        );
    }
}
