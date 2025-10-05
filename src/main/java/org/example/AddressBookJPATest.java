package org.example;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class AddressBookJPATest {
    public void performJPA() {
        // Creating buddies
        BuddyInfo buddy1 = new BuddyInfo();
        buddy1.setId(10);
        buddy1.setName("Alice Cooper");
        buddy1.setNumber("613-555-0001");

        BuddyInfo buddy2 = new BuddyInfo();
        buddy2.setId(11);
        buddy2.setName("Bob Dylan");
        buddy2.setNumber("613-555-0002");

        // Creating AddressBook
        AddressBook addressBook = new AddressBook();
        addressBook.setId(1);
        addressBook.addBuddy(buddy1);
        addressBook.addBuddy(buddy2);

        // Connection to the database through EntityManagerFactory
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("addressBookPer");

        EntityManager em = emf.createEntityManager();

        // Creating a new transaction
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        // Persisting the buddy objects
        em.persist(buddy1);
        em.persist(buddy2);

        // Persisting the address book
        em.persist(addressBook);

        tx.commit();

        // Querying the contents of the database
        Query q = em.createQuery("SELECT ab FROM AddressBook ab");

        @SuppressWarnings("unchecked")
        List<AddressBook> list = q.getResultList();

        System.out.println("List of AddressBooks\n--------------------");

        for (AddressBook ab : list) {
            System.out.println("AddressBook (id=" + ab.getId() + ") with " + ab.getNumBuddies() + " buddies:");
            for (BuddyInfo buddy : ab.getBuddies()) {
                System.out.println(buddy.getName() + " (id=" + buddy.getId() + ")");
            }
        }

        em.close();
        emf.close();
    }

    public static void main(String[] args) {
        AddressBookJPATest test = new AddressBookJPATest();
        test.performJPA();
    }
}