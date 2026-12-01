package app.config;

import app.utils.Utils;
import jakarta.persistence.EntityManagerFactory;
import java.util.Properties;

public final class HibernateConfig {
    private static EntityManagerFactory emf;

    private HibernateConfig() {}

    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        return getEntityManagerFactory(null);
    }

    // Retained for callers that explicitly select a database.
    public static synchronized EntityManagerFactory getEntityManagerFactory(String dbName) {
        if (emf == null || !emf.isOpen()) {
            emf = HibernateEmfBuilder.build(buildProperties(dbName));
        }
        return emf;
    }

    private static Properties buildProperties(String dbName) {
        Properties props = HibernateBaseProperties.createBase();
        // Preserve library data across restarts, including deployed instances.
        props.setProperty("hibernate.hbm2ddl.auto", "update");
        boolean deployed = System.getenv("DEPLOYED") != null;
        String database = dbName == null ? setting("DB_NAME", deployed) : dbName;
        String connection = deployed ? setting("CONNECTION_STR", true) : "jdbc:postgresql://localhost:5432/";
        props.setProperty("hibernate.connection.url", connection + database);
        props.setProperty("hibernate.connection.username", setting("DB_USERNAME", deployed));
        props.setProperty("hibernate.connection.password", setting("DB_PASSWORD", deployed));
        return props;
    }

    private static String setting(String name, boolean deployed) {
        if (!deployed) return Utils.getPropertyValue(name, "config.properties");
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing environment variable: " + name);
        }
        return value.trim();
    }

    public static synchronized void close() {
        if (emf != null && emf.isOpen()) emf.close();
        emf = null;
    }
}
