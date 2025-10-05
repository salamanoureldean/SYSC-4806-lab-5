package org.example;

import org.springframework.data.repository.CrudRepository;

// Extending crudRepo tells spring that this repository is for managing addressbook entities, and that
// their primary key, id, is an int
public interface AddressBookRepository extends CrudRepository<AddressBook, Integer> {

    // Method for spring JPA to auto gen a query that finds all buddyInfo objects with matching id
    AddressBook findById(int id);
}