package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAddressBook {
    private static final Logger log = LoggerFactory.getLogger(SpringAddressBook.class);

    public static void main(String[] args) {
        //  Set up db and create necessary beans
        SpringApplication.run(SpringAddressBook.class, args);
    }

    // @Bean to tell spring that the commandlinerunner object returned by demo is a spring bean, managed by the spring container
    @Bean
    public CommandLineRunner demo(AddressBookRepository addressBookRepository) {
        return (args) -> {
            // Create buddies
            BuddyInfo buddy1 = new BuddyInfo("buddy1", "000-000-0000");
            BuddyInfo buddy2 = new BuddyInfo("buddy2", "111-111-1111");
            BuddyInfo buddy3 = new BuddyInfo("buddy3", "222-222-2222");
            BuddyInfo buddy4 = new BuddyInfo("buddy4", "333-333-3333");

            // Create addressBook to add buddies to
            AddressBook addressBook1 = new AddressBook();
            addressBook1.addBuddy(buddy1);
            addressBook1.addBuddy(buddy2);
            addressBook1.addBuddy(buddy3);

            // Create addressBook to add buddies to
            AddressBook addressBook2 = new AddressBook();
            addressBook2.addBuddy(buddy4);

            // Save addressBook with buddyInfos
            addressBookRepository.save(addressBook1);
            addressBookRepository.save(addressBook2);

            // Fetch all addressBooks
            log.info("AddressBooks found with findAll():");
            log.info("-------------------------------");
            for (AddressBook adBook : addressBookRepository.findAll()) {
                log.info(adBook.toString());
            }
            log.info("");
        };
    }
}
