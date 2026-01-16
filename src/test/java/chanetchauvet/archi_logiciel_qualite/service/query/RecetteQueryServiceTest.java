/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.query;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Tests unitaires pour le service CQRS de lecture des recettes.
 *
 * @since 0.0.1
 */
final class RecetteQueryServiceTest {

    /** Repository mocké. */
    private final RecetteRepository repo = Mockito.mock(
        RecetteRepository.class
    );

    /** Service à tester. */
    private final RecetteQueryService service = new RecetteQueryService(
        this.repo
    );

    @Test
    void shouldFindAllRecettes() {
        final Recette tarte = new Recette("Tarte");
        final Recette pizza = new Recette("Pizza");

        Mockito.when(this.repo.findAll()).thenReturn(List.of(tarte, pizza));

        final List<Recette> recettes = this.service.findAll();

        Assertions.assertEquals(
            2,
            recettes.size(),
            "Nombre de recettes incorrect"
        );
        Assertions.assertEquals(
            "Tarte",
            recettes.get(0).getNom(),
            "Nom incorrect pour la première recette"
        );
        Assertions.assertEquals(
            "Pizza",
            recettes.get(1).getNom(),
            "Nom incorrect pour la deuxième recette"
        );
    }

    @Test
    void shouldFindRecetteById() {
        final Recette tarte = new Recette("Tarte");
        tarte.setId(1L);

        Mockito.when(this.repo.findById(1L)).thenReturn(Optional.of(tarte));

        final Recette found = this.service.findById(1L);

        Assertions.assertEquals(1L, found.getId(), "ID incorrect");
        Assertions.assertEquals("Tarte", found.getNom(), "Nom incorrect");
    }

    @Test
    void shouldThrowIfRecetteNotFound() {
        Mockito.when(this.repo.findById(2L)).thenReturn(Optional.empty());

        final RuntimeException exception = Assertions.assertThrows(
            RuntimeException.class,
            () -> this.service.findById(2L)
        );

        Assertions.assertEquals("Recette non trouvée", exception.getMessage());
    }
}
