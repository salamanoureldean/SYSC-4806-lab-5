package org.example;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class BuddyInfoJPATest {
    public void performJPA() {
        // Creating buddies
        BuddyInfo buddyInfo1 = new BuddyInfo();
        buddyInfo1.setId(1);
        buddyInfo1.setName("Buddy1");
        buddyInfo1.setNumber("000-000-0000");

        BuddyInfo buddyInfo2 = new BuddyInfo();
        buddyInfo2.setId(2);
        buddyInfo2.setName("Buddy2");
        buddyInfo2.setNumber("111-111-1111");

        // Connection to the database through EntityManagerFactory
        // Connection details loaded from persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("addressBookPer");

        EntityManager em = emf.createEntityManager();

        // Creating a new transaction
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        // Persisting the product entity objects
        em.persist(buddyInfo1);
        em.persist(buddyInfo2);

        tx.commit();

        // Querying the contents of the database using JPQL query
        Query q = em.createQuery("select buddy from BuddyInfo buddy");

        @SuppressWarnings("unchecked")
        List<BuddyInfo> list = q.getResultList();

        System.out.println("List of products\n----------");

        for (BuddyInfo buddy : list) {
            System.out.println(buddy.getName() + " (id=" + buddy.getId() + ")");
        }

        em.close();
        emf.close();

    }

    // Add this main method to run the test
    public static void main(String[] args) {
        BuddyInfoJPATest test = new BuddyInfoJPATest();
        test.performJPA();
    }
}
