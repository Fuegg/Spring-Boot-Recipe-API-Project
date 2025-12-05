package CHANET_CHAUVET.Archi_logiciel_qualite.service;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Recette;
import CHANET_CHAUVET.Archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecetteService {

    private final RecetteRepository recetteRepository;

    public RecetteService(RecetteRepository recetteRepository) {
        this.recetteRepository = recetteRepository;
    }

    public List<Recette> findAll() {
        return recetteRepository.findAll();
    }

    public Recette findById(Long id) {
        return recetteRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Recette non trouvée"));
    }

    public Recette create(Recette recette) {
        return recetteRepository.save(recette);
    }

    public Recette update(Long id, Recette recette) {
        Recette existing = findById(id);
        existing.setNom(recette.getNom());
        existing.setIngredients(recette.getIngredients());
        return recetteRepository.save(existing);
    }

    public void delete(Long id) {
        recetteRepository.deleteById(id);
    }
}
