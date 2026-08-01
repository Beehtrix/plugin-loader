package de.igslandstuhl.database.plugins;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

public class PluginYamlValidatorTest {
    @Test
    void verifyApiVersion_acceptsMatchingIntegerVersion() {
        Map<String, Object> yaml = Map.of("apiVersion", 1);
        PluginYamlValidator.verifyApiVersion(yaml, "test.jar");
    }

    @Test
    void verifyApiVersion_acceptsMatchingStringVersion() {
        Map<String, Object> yaml = Map.of("apiVersion", "1");
        PluginYamlValidator.verifyApiVersion(yaml, "test.jar");
    }

    @Test
    void verifyApiVersion_rejectsMissingVersion() {
        Map<String, Object> yaml = Map.of();
        assertThrows(IllegalArgumentException.class, () -> PluginYamlValidator.verifyApiVersion(yaml, "test.jar"));
    }

    @Test
    void verifyApiVersion_rejectsIncompatibleVersion() {
        Map<String, Object> yaml = Map.of("apiVersion", 999);
        assertThrows(IllegalArgumentException.class, () -> PluginYamlValidator.verifyApiVersion(yaml, "test.jar"));
    }

    @Test
    void verifyApiVersion_rejectsNonNumericVersion() {
        Map<String, Object> yaml = Map.of("apiVersion", "one");
        assertThrows(IllegalArgumentException.class, () -> PluginYamlValidator.verifyApiVersion(yaml, "test.jar"));
    }
}
