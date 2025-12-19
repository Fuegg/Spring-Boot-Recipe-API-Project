/*
 * This is a license block.
 * It is required by Qulice.
 */
package chanetchauvet.archi_logiciel_qualite;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests d'intégration pour le contexte de l'application.
 * @since 0.0.1
 */
@SpringBootTest
final class ArchiLogicielQualiteApplicationTests {

    @Test
    void contextLoads() {
        Assertions.assertNotNull(this.toString());
    }
}
