package de.igslandstuhl.database.plugins;

import java.util.Map;

public final class PluginYamlValidator {
    private PluginYamlValidator() {
    }

    public static void verifyApiVersion(Map<String, Object> yaml, String jarName) {
        Object apiVersionObject = yaml.get("apiVersion");
        if (apiVersionObject == null) {
            throw new IllegalArgumentException("Invalid plugin.yml in " + jarName + ": missing apiVersion");
        }

        int apiVersion;
        if (apiVersionObject instanceof Number number) {
            apiVersion = number.intValue();
        } else if (apiVersionObject instanceof String s) {
            try {
                apiVersion = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid plugin.yml in " + jarName + ": apiVersion must be a number", e);
            }
        } else {
            throw new IllegalArgumentException("Invalid plugin.yml in " + jarName + ": apiVersion must be an integer");
        }

        if (apiVersion != PluginLoader.API_VERSION) {
            throw new IllegalArgumentException("Invalid plugin.yml in " + jarName + ": incompatible apiVersion");
        }
    }
}
