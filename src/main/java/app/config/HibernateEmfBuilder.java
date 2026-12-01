package app.config;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import java.util.Properties;

final class HibernateEmfBuilder {
    private HibernateEmfBuilder() {}

    static EntityManagerFactory build(Properties props) {
        Configuration configuration = new Configuration().setProperties(props);
        EntityRegistry.registerEntities(configuration);
        var registry = new StandardServiceRegistryBuilder().applySettings(props).build();
        try {
            return configuration.buildSessionFactory(registry);
        } catch (RuntimeException | Error ex) {
            StandardServiceRegistryBuilder.destroy(registry);
            throw ex;
        }
    }
}
