/*
 * This is a license block.
 * It is required by Qulice.
 */
package chanetchauvet.archi_logiciel_qualite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot.
 * @since 0.0.1
 */
@SpringBootApplication
@SuppressWarnings("PMD.UseUtilityClass")
public class ArchiLogicielQualiteApplication {

    /**
     * Default constructor.
     */
    protected ArchiLogicielQualiteApplication() {
        // Required for Spring Boot structure
    }

    /**
     * Main entry point.
     * @param args Command line arguments
     */
    public static void main(final String... args) {
        SpringApplication.run(ArchiLogicielQualiteApplication.class, args);
    }
}
