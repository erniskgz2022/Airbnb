package java19.util;

import java19.Entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class Util {
    public static SessionFactory getSession() {
        Properties prop = new Properties();
        prop.put(Environment.JAKARTA_JDBC_DRIVER, "org.postgresql.Driver");
        prop.put(Environment.JAKARTA_JDBC_URL, "jdbc:postgresql://localhost:5432/postgres");
        prop.put(Environment.JAKARTA_JDBC_USER, "postgres");
        prop.put(Environment.JAKARTA_JDBC_PASSWORD, "1234");
        prop.put(Environment.HBM2DDL_AUTO, "update");
        prop.put(Environment.DIALECT, "org.hibernate.dialect.PostgreSQLDialect");
        prop.put(Environment.SHOW_SQL, "true");

        Configuration config = new Configuration();
        config.addProperties(prop);
        config.addAnnotatedClass(Agency.class);
        config.addAnnotatedClass(Address.class);
        config.addAnnotatedClass(Customer.class);
        config.addAnnotatedClass(Owner.class);
        config.addAnnotatedClass(House.class);
        config.addAnnotatedClass(Rent_info.class);
        return config.buildSessionFactory();

    }
}
