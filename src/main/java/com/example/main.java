package com.example;

import com.example.entities.Employee;
import com.example.persistence.CustomPersistenceUnitInfo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.Map;

public class main {
    public static void main(String[] args) {

        /*
        * This line tells JPA:
        * ➤ “Load the settings from persistence.xml using the name myPersistenceUnit.”
        * It creates an EntityManagerFactory, which:
        * Parses the config (like database URL, username, password).
        * Sets up the JPA provider (e.g., Hibernate).
        * Gets ready to connect to the database when needed.
        * A thread-safe, heavyweight object.
        * Should be created once per application (e.g., at startup).
        * Used to create EntityManager instances.
        * */

        Map<String,String> props = new HashMap<>();
        props.put("hibernate.show_sql" , "true");
        props.put("hibernate.hbm2ddl.auto","create");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");

        //here we provide custom implementation of Persistence.xml file to load hibernate config
        EntityManagerFactory emf2 = new HibernatePersistenceProvider()
                .createContainerEntityManagerFactory(new CustomPersistenceUnitInfo() , props);

        /*
        * This creates an EntityManager from the factory.
        * It opens a connection to the database (or prepares one).
        * It manages a persistence context, which:
        * Tracks entity objects (like Employee) in memory.
        * Query the database.
        * */
        EntityManager em = emf2.createEntityManager();  //represent Context

        try {
            em.getTransaction().begin();

            Employee emp = new Employee();
            emp.setId(1L);
            emp.setName("Captain");

            em.persist(emp); // add this to persistence context

            em.getTransaction().commit();
        }
        finally {
            em.close();
        }

    }
}
