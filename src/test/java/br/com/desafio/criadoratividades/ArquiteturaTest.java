package br.com.desafio.criadoratividades;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import jakarta.persistence.Entity;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.data.repository.Repository;
import org.springframework.web.bind.annotation.RestController;

/**
 * Regras de arquitetura do projeto. Se este teste falhar, leia a mensagem: ela diz qual
 * classe saiu do padrão e qual regra foi quebrada.
 */
class ArquiteturaTest {

    private static final String BASE = "br.com.desafio.criadoratividades";

    private static JavaClasses classesDoProjeto;

    @BeforeAll
    static void importarClasses() {
        classesDoProjeto = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages(BASE);
    }

    @Test
    void camadasSeguemAOrdemControllerServiceRepositoryModel() {
        layeredArchitecture()
                .consideringOnlyDependenciesInLayers()
                .withOptionalLayers(true)
                .layer("Controller").definedBy("..controller..")
                .layer("Service").definedBy("..service..")
                .layer("Repository").definedBy("..repository..")
                .layer("Model").definedBy("..model..")
                .layer("Client").definedBy("..client..")
                .whereLayer("Controller").mayNotBeAccessedByAnyLayer()
                .whereLayer("Service").mayOnlyBeAccessedByLayers("Controller", "Service")
                .whereLayer("Repository").mayOnlyBeAccessedByLayers("Service")
                .whereLayer("Model").mayOnlyBeAccessedByLayers("Service", "Repository")
                .whereLayer("Client").mayOnlyBeAccessedByLayers("Service")
                .because("o controller chama o service, o service chama o repository (03-backlog, seção 2.3)")
                .allowEmptyShould(true)
                .check(classesDoProjeto);
    }

    @ParameterizedTest(name = "nenhum outro módulo usa o repository ou o model de {0}")
    @ValueSource(strings = {"auth", "cursos", "ia", "atividades", "envios"})
    void outroModuloSoUsaOService(String modulo) {
        String pacote = BASE + "." + modulo;
        noClasses()
                .that().resideOutsideOfPackage(pacote + "..")
                .should().dependOnClassesThat()
                .resideInAnyPackage(pacote + ".repository..", pacote + ".model..")
                .because("um módulo só conversa com outro pelo service, que é o contrato")
                .allowEmptyShould(true)
                .check(classesDoProjeto);
    }

    @Test
    void controllersFicamNaPastaController() {
        classes().that().areAnnotatedWith(RestController.class)
                .should().resideInAPackage("..controller..")
                .allowEmptyShould(true)
                .check(classesDoProjeto);
    }

    @Test
    void entidadesFicamNaPastaModel() {
        classes().that().areAnnotatedWith(Entity.class)
                .should().resideInAPackage("..model..")
                .allowEmptyShould(true)
                .check(classesDoProjeto);
    }

    @Test
    void repositoriosFicamNaPastaRepository() {
        classes().that().areAssignableTo(Repository.class)
                .should().resideInAPackage("..repository..")
                .allowEmptyShould(true)
                .check(classesDoProjeto);
    }
}
