package app.config;

import app.entities.Book;
import app.entities.Member;
import app.entities.Role;
import app.entities.Loan;
import org.hibernate.cfg.Configuration;

final class EntityRegistry {
    private EntityRegistry() {}

    static void registerEntities(Configuration configuration) {
        configuration.addAnnotatedClass(Book.class);
        configuration.addAnnotatedClass(Member.class);
        configuration.addAnnotatedClass(Role.class);
        configuration.addAnnotatedClass(Loan.class);
    }
}
