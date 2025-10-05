package org.example.controllers;

import org.example.AddressBook;
import org.example.BuddyInfo;
import org.example.AddressBookRepository;
import org.springframework.web.bind.annotation.*;

// @Restcontroller converts all return values to be converted to JSON
// @Requestmapping makes it so that this method is reachable from the /api/addressbooks url
@RestController
@RequestMapping("/api/addressbookcontroller")
public class AddressBookController {

    private AddressBookRepository addressBookRepo;

    // Spring injects addressbookrepository
    public AddressBookController(AddressBookRepository addressBookRepo) {
        this.addressBookRepo = addressBookRepo;
    }

    // @postmapping maps POST requests to this method, makes it so that a new addressbook is created
    @PostMapping
    public AddressBook createAddressBook() {
        AddressBook addressBook1 = new AddressBook();
        return addressBookRepo.save(addressBook1);
    }

    // Maps GET requests to this method, makes it so that addressbooks are retrieved
    @GetMapping
    public Iterable<AddressBook> getAll() {
        return addressBookRepo.findAll();
    }

    // Implements update part of crud. Adds a new buddy to an addressbook.
    // @postmapping maps POST reqs to this method.
    // adds buddy to addressbook id in the url
    @PostMapping("/{id}/buddies")
    public AddressBook addBuddy(@PathVariable int id, @RequestBody BuddyInfo buddy) {
        // Find addressbookk
        AddressBook addressBook1 = addressBookRepo.findById(id);

        // raise exception if no addressbook with specified id exists
        if (addressBook1 == null) {
            throw new IllegalArgumentException("AddressBook id: " + id + " not found");
        }

        // Add buddy to the addressbook
        addressBook1.addBuddy(buddy);

        // Save addressbook
        return addressBookRepo.save(addressBook1);
    }

    // @Deletemapping maps DELETE requests to this method
    // url takes in id of th addressbook and index of the buddy to be removed
    @DeleteMapping("/{id}/buddies/{buddyId}")
    public AddressBook removeBuddy(@PathVariable int id, @PathVariable int buddyId) {
        // Find the addressbook with the specified id
        AddressBook addressBook1 = addressBookRepo.findById(id);

        // Handle case where addressbook is not found
        if (addressBook1 == null) {
            throw new IllegalArgumentException("AddressBook id: " + id + " not found");
        }

        // Remove buddy at specified index
        addressBook1.removeBuddyById(buddyId);

        // Save and return the addressbook
        return addressBookRepo.save(addressBook1);
    }
}
