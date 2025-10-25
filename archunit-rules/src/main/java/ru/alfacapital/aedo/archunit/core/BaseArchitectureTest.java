package ru.alfacapital.aedo.archunit.core;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.library.Architectures;

import java.util.function.Supplier;

public class BaseArchitectureTest {
    protected JavaClasses importClasses(String basePackage) {
        return new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages(basePackage);
    }

    protected Architectures.LayeredArchitecture createLayeredArchitecture() {
        return Architectures.layeredArchitecture()
                .consideringAllDependencies()
                .layer("Controller").definedBy("..controller..")
                .layer("Service").definedBy("..service..")
                .layer("Repository").definedBy("..repository..")
                .layer("Model").definedBy("..model..")
                .layer("Configuration").definedBy("..configuration..")
                .layer("DTO").definedBy("..dto..")
                .layer("Exception").definedBy("..exception..")
                .layer("Util").definedBy("..util..");
    }

    protected void validateRule(ArchRule rule, Supplier<JavaClasses> classesSupplier) {
        try {
            rule.check(classesSupplier.get());
        } catch (Exception e) {
            throw new ArchitectureValidationException(
                    "Architecture validation failed: " + e.getMessage(), e);
        }
    }

    public static class ArchitectureValidationException extends RuntimeException {
        public ArchitectureValidationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
