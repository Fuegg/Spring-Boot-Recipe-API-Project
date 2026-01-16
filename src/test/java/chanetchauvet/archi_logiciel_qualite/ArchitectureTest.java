/*
 * This is a license block.
 * It is required by Qulice.
 */
package chanetchauvet.archi_logiciel_qualite;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import com.tngtech.archunit.library.Architectures;
import com.tngtech.archunit.library.dependencies.SlicesRuleDefinition;

/**
 * Tests d'architecture avec ArchUnit.
 * Vérifie le respect des couches et des conventions de nommage.
 * @since 0.0.1
 */
@AnalyzeClasses(packages = "chanetchauvet.archi_logiciel_qualite")
@SuppressWarnings("PMD.TestClassWithoutTestCases")
final class ArchitectureTest {

    /**
     * Vérifie que l'architecture respecte les couches standard.
     * Controller -> Service -> Repository.
     */
    @ArchTest
    static final ArchRule RESPECT_LAYERS = Architectures.layeredArchitecture()
        .consideringOnlyDependenciesInLayers()
        .layer("Controller")
        .definedBy("..controller..")
        .layer("Service")
        .definedBy("..service..")
        .layer("Repository")
        .definedBy("..repository..")
        .whereLayer("Controller")
        .mayNotBeAccessedByAnyLayer()
        .whereLayer("Service")
        .mayOnlyBeAccessedByLayers("Controller")
        .whereLayer("Repository")
        .mayOnlyBeAccessedByLayers("Service");

    /**
     * Vérifie que les classes de service ont un nom se terminant par 'Service'.
     * Exclut les fichiers package-info et les classes de test.
     */
    @ArchTest
    static final ArchRule SERVICE_NAMING = ArchRuleDefinition.classes()
        .that()
        .resideInAPackage("..service..")
        // Ignore les tests unitaires
        .and()
        .haveSimpleNameNotEndingWith("Test")
        // Ignore les métadonnées de package
        .and()
        .haveSimpleNameNotEndingWith("package-info")
        .should()
        .haveSimpleNameEndingWith("Service");

    /**
     * Vérifie que les classes de repository ont un nom se terminant par 'Repository'.
     * Exclut les fichiers package-info.
     */
    @ArchTest
    static final ArchRule REPO_NAMING = ArchRuleDefinition.classes()
        .that()
        .resideInAPackage("..repository..")
        // Ignore les métadonnées de package
        .and()
        .haveSimpleNameNotEndingWith("package-info")
        .should()
        .haveSimpleNameEndingWith("Repository");

    /**
     * Vérifie qu'il n'y a pas de cycles de dépendances entre les packages.
     */
    @ArchTest
    static final ArchRule NO_CYCLES = SlicesRuleDefinition.slices()
        .matching("chanetchauvet.archi_logiciel_qualite.(*)..")
        .should()
        .beFreeOfCycles();

    /**
     * Constructeur privé pour empêcher l'instanciation (classe utilitaire pour les tests).
     */
    private ArchitectureTest() {
        // Constructeur vide intentionnel
    }
}
