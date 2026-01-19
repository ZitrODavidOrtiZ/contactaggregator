package com.gmail.gzitro.contactaggregator.service;

import com.gmail.gzitro.contactaggregator.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    public List<Contact> getAllContacts() {
        List<Contact> allContacts = new ArrayList<>();
        // placeholder for contact aggregation logic
        return allContacts;
    }

    private List<Contact> fetchContactsFromApi(int page) {
        // placeholder for the actual API call.
        List<Contact> contacts = new ArrayList<>();
        return contacts;
    }
}
