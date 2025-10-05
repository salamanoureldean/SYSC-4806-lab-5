package org.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BuddyInfoTest {

    private BuddyInfo buddy;

    @Before
    public void setUp() throws Exception {
        buddy = new BuddyInfo("Salama Nour El Dean", "123-4567-890");
    }

    @Test
    public void getName() {
        // Test getting name
        assertEquals("Salama Nour El Dean", buddy.getName());

        // Different buddy
        BuddyInfo buddy2 = new BuddyInfo("John Doe", "000-0000-000");
        assertEquals("John Doe", buddy2.getName());

        // Test with null name
        BuddyInfo buddy3 = new BuddyInfo(null, "111-1111-111");
        assertNull(buddy3.getName());
    }

    @Test
    public void setName() {
        // Test setting new name
        buddy.setName("Jane Smith");
        assertEquals("Jane Smith", buddy.getName());

        // Test setting to empty string
        buddy.setName("");
        assertEquals("", buddy.getName());

    }

    @Test
    public void getNumber() {
        // Test getting the number
        assertEquals("123-4567-890", buddy.getNumber());

        // Test with null number
        BuddyInfo buddy3 = new BuddyInfo("Jane Smith", null);
        assertNull(buddy3.getNumber());
    }

    @Test
    public void setNumber() {
        // Test setting new number
        buddy.setNumber("111-1111-111");
        assertEquals("111-1111-111", buddy.getNumber());

        // Test setting to null
        buddy.setNumber(null);
        assertNull(buddy.getNumber());

    }
}