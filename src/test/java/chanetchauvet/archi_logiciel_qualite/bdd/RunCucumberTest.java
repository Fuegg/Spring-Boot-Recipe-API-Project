/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.bdd;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Point d'entrée pour l'exécution des tests Cucumber.
 *
 * @since 0.0.1
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty")
@SuppressWarnings("PMD.TestClassWithoutTestCases")
public final class RunCucumberTest {
    // Classe vide, sert juste de point d'entrée pour JUnit
}
