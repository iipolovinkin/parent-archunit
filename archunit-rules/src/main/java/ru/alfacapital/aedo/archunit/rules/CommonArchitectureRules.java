package ru.alfacapital.aedo.archunit.rules;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.library.Architectures;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.*;

public class CommonArchitectureRules {
    public static ArchRule layeredArchitectureRule(JavaClasses classes) {
        return Architectures.layeredArchitecture()
                .consideringAllDependencies()
                .layer("Controller").definedBy("..controller..")
                .layer("Service").definedBy("..service..")
                .layer("Repository").definedBy("..repository..")
                .layer("Model").definedBy("..model..")

                .whereLayer("Controller").mayNotBeAccessedByAnyLayer()
                .whereLayer("Service").mayOnlyBeAccessedByLayers("Controller", "Configuration")
                .whereLayer("Repository").mayOnlyBeAccessedByLayers("Service")
                .as("Layered Architecture Rule");
    }

    public static ArchRule namingConventionRule() {
        return classes()
                .that().resideInAPackage("..service..")
                .and().areNotInterfaces()
                .should().haveNameMatching(".*Service")
                .andShould().beAnnotatedWith("org.springframework.stereotype.Service")
                .as("Service Naming Convention Rule");
    }

    public static ArchRule interfaceSegregationRule() {
        return noClasses()
                .that().resideInAPackage("..service..")
                .should().dependOnClassesThat().resideInAPackage("..controller..")
                .as("Interface Segregation Rule");
    }

    public static ArchRule injectionRule() {
        return noFields()
                .should().beAnnotatedWith("javax.inject.Inject")
                .orShould().beAnnotatedWith("jakarta.inject.Inject")
                .as("Dependency Injection Rule");
    }
}
