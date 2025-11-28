package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Recette;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecetteService {

    @Autowired
    private RecetteRepository recetteRepository;

    public List<Recette> findAll() {
        return recetteRepository.findAll();
    }

    public Recette findById(Long id) {
        return recetteRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Recette non trouvée"));
    }

    public Recette save(Recette recette) {
        return recetteRepository.save(recette);
    }

    public void delete(Long id) {
        recetteRepository.deleteById(id);
    }
}
