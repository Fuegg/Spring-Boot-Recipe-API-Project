/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

/**
 * Service CQRS pour la modification des recettes.
 * Fournit uniquement les opérations de création, mise à jour et suppression.
 *
 * @since 0.0.1
 */
@Service
public final class RecetteCommandService {

    /**
     * Repository pour accéder aux données des recettes.
     */
    private final RecetteRepository repository;
    private final KafkaProducerService kafkaProducer;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Repository des recettes.
     */
    public RecetteCommandService(final RecetteRepository repository) {
        this.repository = repository;
        this.kafkaProducer = kafkaProducer;
    }

    /**
     * Sauvegarde ou met à jour une recette.
     *
     * @param recette La recette à sauvegarder.
     * @return La recette sauvegardée.
     */
    @Retry(name = "recetteServiceRetry", fallbackMethod = "saveFallback")
    public Recette save(final Recette recette) {
        Recette saved = repository.save(recette);
        kafkaProducer.sendMessage(
            "recette-topic",
            "Recette créée : " + saved.getNom()
        );
        return saved;
    }

    public Recette saveFallback(final Recette recette, Throwable t) {
        System.out.println(
            "Échec de la sauvegarde après plusieurs tentatives : " +
                t.getMessage()
        );
        return null;
    }

    /**
     * Supprime une recette par son identifiant.
     *
     * @param id Identifiant de la recette à supprimer.
     */
    public void delete(final Long id) {
        this.repository.deleteById(id);
    }
}
