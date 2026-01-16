/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import chanetchauvet.archi_logiciel_qualite.service.kafka.KafkaProducerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Tests unitaires pour le service CQRS de commande des recettes.
 *
 * @since 0.0.1
 */
final class RecetteCommandServiceTest {

    /** Repository mocké. */
    private final RecetteRepository repo = Mockito.mock(
        RecetteRepository.class
    );

    /** Producteur Kafka mocké. */
    private final KafkaProducerService producer = Mockito.mock(
        KafkaProducerService.class
    );

    /** Service à tester. */
    private final RecetteCommandService service = new RecetteCommandService(
        this.repo,
        this.producer
    );

    @Test
    void shouldSaveRecette() {
        final Recette tarte = new Recette("Tarte");
        Mockito.when(this.repo.save(tarte)).thenReturn(tarte);
        final Recette saved = this.service.save(tarte);
        Assertions.assertEquals(
            "Tarte",
            saved.getNom(),
            "Le nom de la recette est incorrect"
        );
        Mockito.verify(this.producer).sendMessage(
            Mockito.eq("recette-topic"),
            Mockito.contains("Tarte")
        );
    }

    @Test
    void shouldDeleteRecette() {
        this.service.delete(1L);
        Mockito.verify(this.repo).deleteById(1L);
    }
}
