package org.example;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
// AUto configure the MockMVC object to sim web reqs
@AutoConfigureMockMvc
public class IntegrationTest {
    // Inject the mockMVC to the class to perform requests
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAddressBookLifecycle() throws Exception {
        // Create a new addressBook, sim post req to specified url and return its status
        MvcResult createResult = this.mockMvc.perform(post("/api/addressbookcontroller")).andExpect(status().isOk()).andReturn();
        // Read id using Jsonpath from the response string
        int addressBookId = JsonPath.read(createResult.getResponse().getContentAsString(), "$.id");

        // State before adding buddy
        System.out.println("\nSTATE BEFORE ADDRESS BOOK BEFORE ADDING BUDDY");
        // Print the state of the addressbook
        this.mockMvc.perform(get("/addressbooks/" + addressBookId)).andDo(print()).andExpect(status().isOk()).andExpect(content().string(not(containsString("John"))));

        // Add a new buddyInfo
        String newBuddyJson = "{\"name\":\"John\",\"number\":\"111-111-1111\"}";
        // Send post req to url to add buddy
        // Specify the newbuddy as request, and parse the response to get the id
        MvcResult addResult = this.mockMvc.perform(post("/api/addressbookcontroller/" + addressBookId + "/buddies").contentType(MediaType.APPLICATION_JSON).content(newBuddyJson)).andExpect(status().isOk()).andReturn();
        int buddyId = JsonPath.read(addResult.getResponse().getContentAsString(), "$.buddies[0].id");

        // After adding buddy and before deleting
        System.out.println("\nSTATE OF ADDRESS BOOK AFTER ADDING JOHN");
        // Perform get req to fetch state of addressbook with added buddy
        this.mockMvc.perform(get("/addressbooks/" + addressBookId)).andDo(print()).andExpect(status().isOk()).andExpect(content().string(containsString("John")));

        // Remove buddy
        this.mockMvc.perform(delete("/api/addressbookcontroller/" + addressBookId + "/buddies/" + buddyId)).andExpect(status().isOk());

        // After deleting buddy
        System.out.println("\nSTATE AFTER AFTER DELETING JOHN");
        this.mockMvc.perform(get("/addressbooks/" + addressBookId)).andDo(print()).andExpect(status().isOk()).andExpect(content().string(not(containsString("John"))));
    }
}