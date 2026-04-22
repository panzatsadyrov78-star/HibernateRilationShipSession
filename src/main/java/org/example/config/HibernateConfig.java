package org.example.config;

import jakarta.persistence.EntityManager;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {
    public static EntityManager entityManager(){
        Properties properties=new Properties();
        properties.put(Environment.JAKARTA_JDBC_DRIVER, "org.postgresql.Driver");
        properties.put(Environment.JAKARTA_JDBC_URL, "jdbc:postgresql://localhost:5433/postgres");
        properties.put(Environment.JAKARTA_JDBC_USER, "postgres");
        properties.put(Environment.JAKARTA_JDBC_PASSWORD, "1234");
        properties.put(Environment.HBM2DDL_AUTO, "create");
        properties.put(Environment.DIALECT, "org.hibernate.dialect.PostgreSQLDialect");
        properties.put(Environment.SHOW_SQL, true);

        Configuration configuration=new Configuration();
        configuration.setProperties(properties);
        configuration.addAnnotatedClass(org.example.entity.Cart.class);
        configuration.addAnnotatedClass(org.example.entity.Category.class);
        configuration.addAnnotatedClass(org.example.entity.Customer.class);
        configuration.addAnnotatedClass(org.example.entity.Order.class);
        configuration.addAnnotatedClass(org.example.entity.Orderitem.class);
        configuration.addAnnotatedClass(org.example.entity.Product.class);


        return configuration.buildSessionFactory().createEntityManager();
    }
}
