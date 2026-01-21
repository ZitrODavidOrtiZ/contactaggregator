package com.gmail.gzitro.contactaggregator.service;

import com.gmail.gzitro.contactaggregator.model.Contact;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {

    private ContactService contactService;

    @BeforeEach
    void setUp() {
        WebClient webClient = WebClient.builder()
                .baseUrl("https://candidate-challenge-api-489237493095.us-central1.run.app")
                .defaultHeader("Authorization", "Bearer J7ybt6jv6pdJ4gyQP9gNonsY")
                .build();
        contactService = new ContactService(webClient, "/api/v1/contacts");
    }

    @Test
    void getAllContacts_ShouldReturnAllContacts() {
        List<Contact> contacts = contactService.getAllContacts();
        assertNotNull(contacts);
        assertEquals(40, contacts.size());
        assertAll("each contact has all required fields",
                contacts.stream()
                        .map(c -> () -> {
                            assertAll(
                                    () -> assertNotNull(c.getId(), "id must not be null"),
                                    () -> assertNotNull(c.getName(), "name must not be null"),
                                    () -> assertNotNull(c.getEmail(), "email must not be null"),
                                    () -> assertNotNull(c.getSource(), "source must not be null"),
                                    () -> assertNotNull(c.getCreatedAt(), "createdAt must not be null"),
                                    () -> assertNotNull(c.getUpdatedAt(), "updatedAt must not be null")
                            );
                        })
        );
    }
}
