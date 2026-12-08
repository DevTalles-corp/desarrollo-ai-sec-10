package com.devtalles.rental.architecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(
        packages = "com.devtalles.rental",
        importOptions = ImportOption.DoNotIncludeTests.class
)
class SolidArchitectureTests {

    @ArchTest
    static final ArchRule NO_UNSUPPORTED_OPERATIONS = noClasses()
            .should().dependOnClassesThat().haveFullyQualifiedName("java.lang.UnsupportedOperationException");
}
