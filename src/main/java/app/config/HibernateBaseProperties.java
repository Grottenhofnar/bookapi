package app.config;

import java.util.Properties;

final class HibernateBaseProperties {
    private HibernateBaseProperties() {}

    static Properties createBase() {
        Properties props = new Properties();
        props.setProperty("hibernate.connection.driver_class", "org.postgresql.Driver");
        props.setProperty("hibernate.current_session_context_class", "thread");
        props.setProperty("hibernate.show_sql", "false");
        props.setProperty("hibernate.format_sql", "false");
        props.setProperty("hibernate.use_sql_comments", "false");
        props.setProperty("hibernate.connection.provider_class", "org.hibernate.hikaricp.internal.HikariCPConnectionProvider");
        props.setProperty("hibernate.hikari.maximumPoolSize", "10");
        props.setProperty("hibernate.hikari.minimumIdle", "2");
        props.setProperty("hibernate.hikari.connectionTimeout", "20000");
        return props;
    }
}
