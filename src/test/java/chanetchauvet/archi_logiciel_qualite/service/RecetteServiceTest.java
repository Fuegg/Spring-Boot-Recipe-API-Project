/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Tests unitaires pour le service RecetteService.
 * @since 0.0.1
 */
final class RecetteServiceTest {

    /**
     * Repository mocké.
     */
    private final RecetteRepository repo = Mockito.mock(
        RecetteRepository.class
    );

    /**
     * Service à tester.
     */
    private final RecetteService service = new RecetteService(this.repo);

    @Test
    void shouldFindAll() {
        Mockito.when(this.repo.findAll()).thenReturn(
            List.of(new Recette("Tarte"), new Recette("Pizza"))
        );
        final List<Recette> list = this.service.findAll();
        Assertions.assertEquals(
            2,
            list.size(),
            "La taille de la liste est incorrecte"
        );
    }

    @Test
    void shouldFindById() {
        final Recette recette = new Recette("Tarte");
        recette.setId(1L);
        Mockito.when(this.repo.findById(1L)).thenReturn(Optional.of(recette));
        final Recette result = this.service.findById(1L);
        Assertions.assertEquals(
            "Tarte",
            result.getNom(),
            "Le nom de la recette est incorrect"
        );
    }

    @Test
    void shouldSave() {
        final Recette recette = new Recette("Salade");
        Mockito.when(this.repo.save(recette)).thenReturn(recette);
        final Recette saved = this.service.save(recette);
        Assertions.assertEquals(
            "Salade",
            saved.getNom(),
            "Le nom sauvegardé est incorrect"
        );
    }

    @Test
    void shouldDelete() {
        this.service.delete(1L);
        Mockito.verify(this.repo).deleteById(1L);
    }
}
