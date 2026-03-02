//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 3 Milestone
//Date: January 22, 2026

package main;

import java.util.HashMap;
import java.util.Map;

//responsible for adding, deleting, and updating contacts in a map
public class ContactService {
	private final Map<String, Contact> contacts = new HashMap<>(); //use final map so map reference cannot change but contents can

    // Add a contact
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null"); //prevents adding a null contact
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists"); //prevents duplicates
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist"); 
        }
        contacts.remove(contactId); //if contact exists, it is removed from map
    }

    //All update methods retrieve contact by ID and updates the appropriate field
    
    // Update first name
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    // Update last name
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    // Update phone
    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    // Update address
    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }

    // Helper method to check if contact exists and throws an error if not, returns contact if it does
    // Keeps every method from having to repeat code across every update method
    private Contact getContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        return contacts.get(contactId);
    }
}
