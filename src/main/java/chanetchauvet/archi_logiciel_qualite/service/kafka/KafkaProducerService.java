/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Service pour l'envoi de messages Kafka.
 *
 * @since 0.0.1
 */
@Service
public final class KafkaProducerService {

    /**
     * Template Kafka pour l'envoi de messages.
     */
    private final KafkaTemplate<String, String> template;

    /**
     * Constructeur avec injection de dépendance.
     * @param template Le template Kafka.
     */
    public KafkaProducerService(final KafkaTemplate<String, String> template) {
        this.template = template;
    }

    /**
     * Envoie un message dans un topic Kafka.
     * @param topic Le nom du topic.
     * @param message Le contenu du message.
     */
    public void sendMessage(final String topic, final String message) {
        this.template.send(topic, message);
    }
}
