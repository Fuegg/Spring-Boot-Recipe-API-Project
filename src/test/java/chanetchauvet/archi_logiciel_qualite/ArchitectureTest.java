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
 * Adapté pour l'architecture CQRS.
 * @since 0.0.1
 */
@AnalyzeClasses(packages = "chanetchauvet.archi_logiciel_qualite")
@SuppressWarnings("PMD.TestClassWithoutTestCases")
final class ArchitectureTest {

    /**
     * Vérifie le respect des couches CQRS.
     * CommandController -> CommandService -> Repository
     * QueryController -> QueryService -> Repository
     */
    @ArchTest
    static final ArchRule CQRS_LAYERS = Architectures.layeredArchitecture()
        .consideringOnlyDependenciesInLayers()
        // Définition des couches Command
        .layer("CommandController")
        .definedBy("..controller.command..")
        .layer("CommandService")
        .definedBy("..service.command..")
        // Définition des couches Query
        .layer("QueryController")
        .definedBy("..controller.query..")
        .layer("QueryService")
        .definedBy("..service.query..")
        // Couche Repository (commune dans ton tree actuel)
        .layer("Repository")
        .definedBy("..repository..")
        // Règles de dépendance
        .whereLayer("CommandController")
        .mayNotBeAccessedByAnyLayer()
        .whereLayer("QueryController")
        .mayNotBeAccessedByAnyLayer()
        .whereLayer("CommandService")
        .mayOnlyBeAccessedByLayers("CommandController")
        .whereLayer("QueryService")
        .mayOnlyBeAccessedByLayers("QueryController")
        .whereLayer("Repository")
        .mayOnlyBeAccessedByLayers("CommandService", "QueryService");

    /**
     * Vérifie le nommage des composants Command.
     * Doivent se terminer par 'CommandController' ou 'CommandService'.
     */
    @ArchTest
    static final ArchRule COMMAND_NAMING = ArchRuleDefinition.classes()
        .that()
        .resideInAPackage("..command..")
        .and()
        .haveSimpleNameNotEndingWith("package-info")
        .and()
        .haveSimpleNameNotEndingWith("Test")
        .should()
        .haveSimpleNameEndingWith("CommandController")
        .orShould()
        .haveSimpleNameEndingWith("CommandService");

    /**
     * Vérifie le nommage des composants Query.
     * Doivent se terminer par 'QueryController' ou 'QueryService'.
     */
    @ArchTest
    static final ArchRule QUERY_NAMING = ArchRuleDefinition.classes()
        .that()
        .resideInAPackage("..query..")
        .and()
        .haveSimpleNameNotEndingWith("package-info")
        .and()
        .haveSimpleNameNotEndingWith("Test")
        .should()
        .haveSimpleNameEndingWith("QueryController")
        .orShould()
        .haveSimpleNameEndingWith("QueryService");

    /**
     * Vérifie qu'il n'y a pas de cycles.
     */
    @ArchTest
    static final ArchRule NO_CYCLES = SlicesRuleDefinition.slices()
        .matching("chanetchauvet.archi_logiciel_qualite.(*)..")
        .should()
        .beFreeOfCycles();

    /**
     * Constructeur privé.
     */
    private ArchitectureTest() {
        // Constructeur vide intentionnel
    }
}
