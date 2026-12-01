package app.utils;

import app.exceptions.ApiException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Utils {
    private Utils() {}

    public static String getPropertyValue(String propName, String resourceName) {
        try (InputStream input = Utils.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (input == null) throw new ApiException(500, "Resource not found: " + resourceName);
            Properties props = new Properties();
            props.load(input);
            String value = props.getProperty(propName);
            if (value == null || value.isBlank()) {
                throw new ApiException(500, "Property " + propName + " not found in " + resourceName);
            }
            return value.trim();
        } catch (IOException ex) {
            throw new ApiException(500, "Could not read resource: " + resourceName);
        }
    }
}
