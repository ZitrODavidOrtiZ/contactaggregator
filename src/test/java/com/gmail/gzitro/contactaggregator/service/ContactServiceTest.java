package com.gmail.gzitro.contactaggregator.service;

import com.gmail.gzitro.contactaggregator.model.Contact;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {

    private ContactService contactService;

    @BeforeEach
    void setUp() {
        contactService = new ContactService();
    }

    @Test
    void getAllContacts_ShouldReturnAllContacts() {
        List<Contact> contacts = contactService.getAllContacts();
        assertNotNull(contacts);
        // placeholder for expected size, adjust as necessary
        // assertEquals(30, contacts.size());
    }
}
