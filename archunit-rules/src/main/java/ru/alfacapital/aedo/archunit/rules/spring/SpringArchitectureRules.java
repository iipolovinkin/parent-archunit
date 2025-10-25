package ru.alfacapital.aedo.archunit.rules.spring;

import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

public class SpringArchitectureRules {
    public static ArchRule controllerRule() {
        return classes()
                .that().resideInAPackage("..controller..")
                .should().beAnnotatedWith("org.springframework.web.bind.annotation.RestController")
                .orShould().beAnnotatedWith("org.springframework.stereotype.Controller")
                .andShould().haveNameMatching(".*Controller")
                .as("Spring Controller Rule");
    }

    public static ArchRule serviceRule() {
        return classes()
                .that().resideInAPackage("..service..")
                .and().areNotInterfaces()
                .should().beAnnotatedWith("org.springframework.stereotype.Service")
                .andShould().haveNameMatching(".*Service")
                .as("Spring Service Rule");
    }

    public static ArchRule repositoryRule() {
        return classes()
                .that().resideInAPackage("..repository..")
                .should().beAnnotatedWith("org.springframework.stereotype.Repository")
                .orShould().beAnnotatedWith("org.springframework.data.jpa.repository.JpaRepository")
                .as("Spring Repository Rule");
    }

    public static ArchRule configurationRule() {
        return classes()
                .that().areAnnotatedWith("org.springframework.context.annotation.Configuration")
                .should().resideInAPackage("..configuration..")
                .andShould().haveNameMatching(".*Config")
                .as("Spring Configuration Rule");
    }
}
