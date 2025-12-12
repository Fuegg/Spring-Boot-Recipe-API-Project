package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import static org.assertj.core.api.Assertions.assertThat;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Recette;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class RecetteServiceTest {

    private final RecetteRepository repo = Mockito.mock(
        RecetteRepository.class
    );
    private final RecetteService service = new RecetteService(repo);

    @Test
    void testFindAll() {
        Mockito.when(repo.findAll()).thenReturn(
            List.of(new Recette("Tarte"), new Recette("Pizza"))
        );

        List<Recette> list = service.findAll();

        assertThat(list).hasSize(2);
    }

    @Test
    void testFindById() {
        Recette r = new Recette("Tarte");
        r.setId(1L);

        Mockito.when(repo.findById(1L)).thenReturn(Optional.of(r));

        Recette result = service.findById(1L);

        assertThat(result.getNom()).isEqualTo("Tarte");
    }

    @Test
    void testSave() {
        Recette r = new Recette("Salade");

        Mockito.when(repo.save(r)).thenReturn(r);

        Recette saved = service.save(r);

        assertThat(saved.getNom()).isEqualTo("Salade");
    }

    @Test
    void testDelete() {
        service.delete(1L);
        Mockito.verify(repo).deleteById(1L);
    }
}
