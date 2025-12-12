package chanetchauvet.archi_logiciel_qualite.controller;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.service.RecetteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recettes")
public class RecetteController {

    @Autowired
    private RecetteService recetteService;

    @GetMapping
    public List<Recette> getAll() {
        return recetteService.findAll();
    }

    @GetMapping("/{id}")
    public Recette getById(@PathVariable Long id) {
        return recetteService.findById(id);
    }

    @PostMapping
    public Recette create(@RequestBody Recette recette) {
        return recetteService.save(recette);
    }

    @PutMapping("/{id}")
    public Recette update(@PathVariable Long id, @RequestBody Recette recette) {
        recette.setId(id);
        return recetteService.save(recette);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        recetteService.delete(id);
    }
}
