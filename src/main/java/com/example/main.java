package com.example;

import com.example.entities.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");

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
