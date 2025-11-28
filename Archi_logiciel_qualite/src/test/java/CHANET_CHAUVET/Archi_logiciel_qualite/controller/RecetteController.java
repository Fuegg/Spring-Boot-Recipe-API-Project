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
