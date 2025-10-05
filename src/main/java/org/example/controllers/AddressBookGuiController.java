package org.example.controllers;

import org.example.AddressBook;
import org.example.AddressBookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AddressBookGuiController {
    private final AddressBookRepository addressBookRepo;

    public AddressBookGuiController(AddressBookRepository addressBookRepo) {
        this.addressBookRepo = addressBookRepo;
    }

    // Display buddies for a specific address book
    @GetMapping("/addressbooks/{id}")
    public String viewAddressBook(@PathVariable int id, Model model) {
        // Let spring query db
        AddressBook addressBook = addressBookRepo.findById(id);

        // Pass addressbook and its buddies to the template
        model.addAttribute("addressBook", addressBook);
        model.addAttribute("buddies", addressBook.getBuddies());

        return "addressbook";
    }

    // List all address books
    @GetMapping("/addressbooks")
    public String listAddressBooks(Model model) {
        model.addAttribute("addressBooks", addressBookRepo.findAll());
        return "addressbooklist";
    }
}