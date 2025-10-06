package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;

import java.util.ArrayList;
import java.util.List;

@Entity
public class AddressBook {
    // fetchtype.eager loads all associated buddies immediately when an addressbook is loaded
    // cascadetype.all makes sure an action done to addressbook gets done to its associated buddyinfo (ex save, remove, merge,etc)
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BuddyInfo> buddyList;

    @Id
    @GeneratedValue
    private int id;

    public AddressBook() {
        this.buddyList = new ArrayList<>();
    }

    public void addBuddy(BuddyInfo buddy) {
        buddyList.add(buddy);
    }

    public boolean removeBuddy(BuddyInfo buddy) {
        return buddyList.remove(buddy);
    }

    public void removeBuddyByIndex(int index) {
        buddyList.remove(index);
    }

    public void removeBuddyById(int buddyId) {
        for (int i = 0; i < buddyList.size(); i++) {
            BuddyInfo buddy = buddyList.get(i);
            if (buddy.getId() != null && buddy.getId() == buddyId) {
                buddyList.remove(i);
                break;
            }
        }
    }

    // List buddies
    public List<BuddyInfo> getBuddies() {
        return new ArrayList<>(buddyList);
    }

    public int getNumBuddies() {
        return buddyList.size();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isEmpty() {
        return buddyList.isEmpty();
    }

    // Find a buddy by name
    public BuddyInfo findName(String name) {
        for (BuddyInfo buddy : buddyList) {
            if (buddy.getName().equals(name)) {
                return buddy;
            }
        }
        return null;
    }

    public void setBuddies(List<BuddyInfo> buddyList) {
        this.buddyList = buddyList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Buddies in addressBook:\n");
        for (BuddyInfo buddy : buddyList) {
            sb.append("  ").append(buddy.toString()).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // Create AddressBook
        AddressBook addressBook = new AddressBook();

        // Create BuddyInfo objects
        BuddyInfo buddy1 = new BuddyInfo("Salama Nour El Dean", "123-4567-890");
        BuddyInfo buddy2 = new BuddyInfo("John Doe", "000-0000-000");
        BuddyInfo buddy3 = new BuddyInfo("Jane Smith", "111-1111-111");

        // Add buddies to the address book
        addressBook.addBuddy(buddy1);
        addressBook.addBuddy(buddy2);
        addressBook.addBuddy(buddy3);

        System.out.println(addressBook);
    }
}