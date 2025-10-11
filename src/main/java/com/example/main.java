package com.example;

import com.example.entities.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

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
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");

        /*
        * This creates an EntityManager from the factory.
        * It opens a connection to the database (or prepares one).
        * It manages a persistence context, which:
        * Tracks entity objects (like Employee) in memory.
        * Query the database.
        * */
        EntityManager em = emf.createEntityManager();  //represent Context

        try {
            em.getTransaction().begin();

            Employee emp = new Employee();
            emp.setId(2L);
            emp.setName("Captain");

            em.persist(emp); // add this to persistence context

            em.getTransaction().commit();
        }
        finally {
            em.close();
        }

    }
}
