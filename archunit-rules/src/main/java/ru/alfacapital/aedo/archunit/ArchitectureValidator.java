package ru.alfacapital.aedo.archunit;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import ru.alfacapital.aedo.archunit.rules.CommonArchitectureRules;
import ru.alfacapital.aedo.archunit.rules.spring.SpringArchitectureRules;

public class ArchitectureValidator {
    private final JavaClasses classes;
    private final String basePackage;

    public ArchitectureValidator(String basePackage) {
        this.basePackage = basePackage;
        this.classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages(basePackage);
    }

    public ArchitectureValidator validateLayeredArchitecture() {
        CommonArchitectureRules.layeredArchitectureRule(classes).check(classes);
        return this;
    }

    public ArchitectureValidator validateNamingConventions() {
        CommonArchitectureRules.namingConventionRule().check(classes);
        return this;
    }

    public ArchitectureValidator validateSpringRules() {
        SpringArchitectureRules.controllerRule().check(classes);
        SpringArchitectureRules.serviceRule().check(classes);
        SpringArchitectureRules.repositoryRule().check(classes);
        SpringArchitectureRules.configurationRule().check(classes);
        return this;
    }

    public ArchitectureValidator validateAll() {
        return validateLayeredArchitecture()
                .validateNamingConventions()
                .validateSpringRules();
    }
}
