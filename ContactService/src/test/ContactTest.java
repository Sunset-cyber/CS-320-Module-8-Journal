//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 3 Milestone
//Date: January 22, 2026

package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import main.Contact; //allows test to use Contact class

public class ContactTest {
	
	@Test //uses of @Test to mark each method as a test case
    public void testContactCreationSuccess() {
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        assertEquals("1", contact.getContactId());
        assertEquals("Robert", contact.getFirstName());
        assertEquals("Szabo", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Sesame Street", contact.getAddress());
    }

    @Test
    public void testInvalidContactId() { //
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Robert", "Szabo", "1234567890", "123 Sesame Street");//enters a null argument for contact ID to confirm exception
        });
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", null, "Szabo", "1234567890", "123 Sesame Street");//enters null argument for first name to confirm exception
        });
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Robert", null, "1234567890", "123 Sesame Street");//same for last name
        });
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Robert", "Szabo", "12345", "123 Sesame Street"); //enters an invalid argument for phone number to confirm exception
        });
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Robert", "Szabo", "1234567890", null);//null address to confirm exception
        });
    }

    @Test
    public void testSetters() {//test creates a valid contact, updates each field, and confirms they were applied correctly
        Contact contact = new Contact("1", "Robert", "Szabo", "1234567890", "123 Sesame Street");
        contact.setFirstName("Michelle");
        contact.setLastName("Lesniewski");
        contact.setPhone("2345678901");
        contact.setAddress("122 Sesame Street");

        assertEquals("Michelle", contact.getFirstName());
        assertEquals("Lesniewski", contact.getLastName());
        assertEquals("2345678901", contact.getPhone());
        assertEquals("122 Sesame Street", contact.getAddress());
    }
}
