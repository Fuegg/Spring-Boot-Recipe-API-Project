@Service
public class RecetteService {

    @Autowired
    private RecetteRepository recetteRepository;

    public List<Recette> findAll() {
        return recetteRepository.findAll();
    }

    public Recette findById(Long id) {
        return recetteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recette non trouvée"));
    }

    public Recette save(Recette recette) {
        return recetteRepository.save(recette);
    }

    public void delete(Long id) {
        recetteRepository.deleteById(id);
    }
}
