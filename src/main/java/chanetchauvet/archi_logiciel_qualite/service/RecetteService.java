package chanetchauvet.archi_logiciel_qualite.service;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Service pour gérer les opérations liées aux Recettes.
 * Il encapsule la logique métier et l'accès au repository.
 *
 * @since 0.0.1
 */
@Service
public class RecetteService {

    /**
     * Repository pour accéder aux données des recettes.
     */
    private final RecetteRepository repository;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository le repository des recettes
     */
    public RecetteService(final RecetteRepository repository) {
        this.repository = repository;
    }

    /**
     * Retourne toutes les recettes.
     *
     * @return liste de toutes les recettes
     */
    public List<Recette> findAll() {
        return repository.findAll();
    }

    /**
     * Recherche une recette par son identifiant.
     *
     * @param id identifiant de la recette
     * @return la recette trouvée
     * @throws RuntimeException si la recette n'existe pas
     */
    public Recette findById(final Long id) {
        return repository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Recette non trouvée"));
    }

    /**
     * Sauvegarde ou met à jour une recette.
     *
     * @param recette la recette à sauvegarder
     * @return la recette sauvegardée
     */
    public Recette save(final Recette recette) {
        return repository.save(recette);
    }

    /**
     * Supprime une recette par son identifiant.
     *
     * @param id identifiant de la recette à supprimer
     */
    public void delete(final Long id) {
        repository.deleteById(id);
    }
}
