package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Recette;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RecetteService {

    private final RecetteRepository repo;

    public RecetteService(RecetteRepository repo) {
        this.repo = repo;
    }

    public List<Recette> findAll() {
        return repo.findAll();
    }

    public Recette findById(Long id) {
        return repo
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Recette non trouvée"));
    }

    public Recette save(Recette recette) {
        return repo.save(recette);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
