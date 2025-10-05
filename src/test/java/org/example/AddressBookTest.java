package org.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AddressBookTest {

    private AddressBook addressBook;
    private BuddyInfo buddy1;
    private BuddyInfo buddy2;
    private BuddyInfo buddy3;

    @Before
    public void setUp() throws Exception {
        addressBook = new AddressBook();
        buddy1 = new BuddyInfo("Salama Nour El Dean", "123-4567-890");
        buddy2 = new BuddyInfo("John Doe", "000-0000-000");
        buddy3 = new BuddyInfo("Jane Smith", "111-1111-111");
    }

    @Test
    public void addBuddy() {
        // Test adding a buddy
        addressBook.addBuddy(buddy1);
        assertEquals(1, addressBook.getNumBuddies());
        assertFalse(addressBook.isEmpty());

        // Test adding multiple buddies
        addressBook.addBuddy(buddy2);
        assertEquals(2, addressBook.getNumBuddies());

        // Test adding null buddy
        addressBook.addBuddy(null);
        assertEquals(3, addressBook.getNumBuddies());
    }

    @Test
    public void removeBuddy() {
        // Add buddies
        addressBook.addBuddy(buddy1);
        addressBook.addBuddy(buddy2);

        // Test removing a buddy
        boolean removed = addressBook.removeBuddy(buddy1);
        assertTrue(removed);
        assertEquals(1, addressBook.getNumBuddies());

        // Test removing a buddy that doesn't exist
        boolean removed2 = addressBook.removeBuddy(buddy1);
        assertFalse(removed2);
        assertEquals(1, addressBook.getNumBuddies());

    }

    @Test
    public void getBuddies() {
        // Test empty address book
        assertTrue(addressBook.getBuddies().isEmpty());

        // Add buddies
        addressBook.addBuddy(buddy1);
        addressBook.addBuddy(buddy2);

        // Check that list contains or doesn't contain buddies
        assertEquals(2, addressBook.getBuddies().size());
        assertTrue(addressBook.getBuddies().contains(buddy1));
        assertTrue(addressBook.getBuddies().contains(buddy2));
        assertFalse(addressBook.getBuddies().contains(buddy3));
    }

    @Test
    public void getNumBuddies() {
        // Test empty address book
        assertEquals(0, addressBook.getNumBuddies());

        // Add and test
        addressBook.addBuddy(buddy1);
        assertEquals(1, addressBook.getNumBuddies());

        addressBook.addBuddy(buddy2);
        assertEquals(2, addressBook.getNumBuddies());

        addressBook.addBuddy(buddy3);
        assertEquals(3, addressBook.getNumBuddies());

        // Remove and test
        addressBook.removeBuddy(buddy1);
        assertEquals(2, addressBook.getNumBuddies());
    }

    @Test
    public void findName() {
        // Test finding in empty address book
        BuddyInfo notFound = addressBook.findName("Salama Nour El Dean");
        assertNull(notFound);

        // Add buddies
        addressBook.addBuddy(buddy1);
        addressBook.addBuddy(buddy2);
        addressBook.addBuddy(buddy3);

        // Test finding existing buddy
        BuddyInfo found = addressBook.findName("Salama Nour El Dean");
        assertNotNull(found);
        assertEquals(buddy1, found);
        assertEquals("Salama Nour El Dean", found.getName());
        assertEquals("123-4567-890", found.getNumber());

        // Test finding another buddy
        BuddyInfo foundJohn = addressBook.findName("John Doe");
        assertNotNull(foundJohn);
        assertEquals(buddy2, foundJohn);

        // Test finding non-existent buddy
        BuddyInfo notFoundBuddy = addressBook.findName("dididiididididi");
        assertNull(notFoundBuddy);
    }

    @Test
    public void testIsEmpty() {
        assertTrue(addressBook.isEmpty());

        addressBook.addBuddy(buddy1);
        assertFalse(addressBook.isEmpty());
    }

    @Test
    public void testToString() {
        // Test empty address book
        String emptyResult = addressBook.toString();
        assertTrue(emptyResult.contains("Buddies in list"));

        // Test with buddies
        addressBook.addBuddy(buddy1);
        addressBook.addBuddy(buddy2);

        String result = addressBook.toString();
        assertTrue(result.contains("Salama Nour El Dean"));
        assertTrue(result.contains("John Doe"));
    }
}