//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 3 Milestone
//Date: January 22, 2026

package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

//gives access to Contact and ContactService classes
import main.Contact;
import main.ContactService;

public class ContactServiceTest {//contains unit tests to ensure ContactService behaves as intended
	@Test
    public void testAddContactSuccess() {//creates new contact service and a valid contact, adding it to the service. If no exception, it passes.
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        service.addContact(contact);
    }

    @Test
    public void testAddDuplicateContactId() {//tries to add an additional contact with the same contact ID, expecting an exception for an illegal argument
        ContactService service = new ContactService();
        Contact contact1 = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        Contact contact2 = new Contact("1", "Michelle", "Lesniewski", "2345678901", "122 Sesame Street");

        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    @Test
    public void testDeleteContact() {//adds a contact, deletes it, attempts to delete it again, expects an exception meaning deletion worked
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        service.addContact(contact);
        service.deleteContact("1");
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("1");
        });
    }

    @Test
    public void testUpdateFirstName() {//updates contact's first name and confirms change applied to the correct contact object
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        service.addContact(contact);
        service.updateFirstName("1", "Michelle");
        assertEquals("Michelle", contact.getFirstName());
    }

    @Test
    public void testUpdateLastName() {//same as first name, but for last name
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        service.addContact(contact);
        service.updateLastName("1", "Lesniewski");
        assertEquals("Lesniewski", contact.getLastName());
    }

    @Test
    public void testUpdatePhone() {//updates the phone number and verifies the new value
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Robert", "Doe", "1234567890", "123 Sesame Street");
        service.addContact(contact);
        service.updatePhone("1", "2345678901");
        assertEquals("2345678901", contact.getPhone());
    }

    @Test
    public void testUpdateAddress() {//updates address and confirms the update was successful
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Main Street");
        service.addContact(contact);
        service.updateAddress("1", "122 Sesame Street");
        assertEquals("122 Sesame Street", contact.getAddress());
    }
}
