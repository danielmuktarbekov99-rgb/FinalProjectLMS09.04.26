package config;

import entity.Courses;
import entity.Instructors;
import entity.Lessons;
import entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {

    public static EntityManager getEntityManager() {
        Properties prop = new Properties();

        prop.put(Environment.JAKARTA_JDBC_DRIVER, "org.postgresql.Driver");
        prop.put(Environment.JAKARTA_JDBC_URL, "jdbc:postgresql://localhost:5432/postgres");
        prop.put(Environment.JAKARTA_JDBC_USER, "postgres");
        prop.put(Environment.JAKARTA_JDBC_PASSWORD, "1234");
        prop.put(Environment.HBM2DDL_AUTO, "update");
        prop.put(Environment.DIALECT, "org.hibernate.dialect.PostgreSQLDialect");
        prop.put(Environment.SHOW_SQL, "true");

        Configuration configuration = new Configuration();
        configuration.addProperties(prop);
        configuration.addAnnotatedClass(Courses.class);
        configuration.addAnnotatedClass(Instructors.class);
        configuration.addAnnotatedClass(Lessons.class);
        configuration.addAnnotatedClass(Students.class);
        return configuration.buildSessionFactory().createEntityManager();

    }
}

