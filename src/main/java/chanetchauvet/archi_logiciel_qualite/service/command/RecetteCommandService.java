/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.command;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import chanetchauvet.archi_logiciel_qualite.repository.RecetteRepository;
import chanetchauvet.archi_logiciel_qualite.service.kafka.KafkaProducerService;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
     * Logger de la classe.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(
        RecetteCommandService.class
    );

    /**
     * Repository pour accéder aux données des recettes.
     */
    private final RecetteRepository repository;

    /**
     * Service Producteur Kafka.
     */
    private final KafkaProducerService producer;

    /**
     * Constructeur pour l'injection de dépendances.
     *
     * @param repository Repository des recettes.
     * @param producer Service Kafka pour l'envoi de messages.
     */
    public RecetteCommandService(
        final RecetteRepository repository,
        final KafkaProducerService producer
    ) {
        this.repository = repository;
        this.producer = producer;
    }

    /**
     * Sauvegarde ou met à jour une recette.
     *
     * @param recette La recette à sauvegarder.
     * @return La recette sauvegardée.
     */
    @Retry(name = "recetteServiceRetry", fallbackMethod = "saveFallback")
    public Recette save(final Recette recette) {
        final Recette saved = this.repository.save(recette);
        this.producer.sendMessage(
            "recette-topic",
            String.format("Recette créée : %s", saved.getNom())
        );
        return saved;
    }

    /**
     * Méthode de fallback en cas d'échec de la sauvegarde.
     *
     * @param recette La recette qui n'a pas pu être sauvegardée.
     * @param throwable L'exception levée.
     * @return Null (valeur de retour par défaut en cas d'échec).
     */
    public Recette saveFallback(
        final Recette recette,
        final Throwable throwable
    ) {
        if (this.repository == null) {
            throw new IllegalStateException("Repository non initialisé");
        }
        RecetteCommandService.LOGGER.error(
            "Échec de la sauvegarde de '{}' après plusieurs tentatives : {}",
            recette.getNom(),
            throwable.getMessage()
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

    /**
     * Applique une mise à jour partielle (PATCH).
     *
     * @param id L'identifiant de la recette.
     * @param modifications Les modifications à appliquer.
     * @return La recette mise à jour.
     */
    public Recette patch(
        final Long id,
        final Recette modifications
    ) {
        return this.repository.findById(id)
            .map(
                recetteExistante -> {
                    if (modifications.getNom() != null) {
                        recetteExistante.setNom(modifications.getNom());
                    }
                    if (modifications.getDescription() != null) {
                        recetteExistante.setDescription(
                            modifications.getDescription()
                        );
                    }
                    return this.save(recetteExistante);
                }
            )
            .orElseThrow(
                () -> new RuntimeException(
                    String.format("Recette non trouvée : %d", id)
                )
            );
    }
}

