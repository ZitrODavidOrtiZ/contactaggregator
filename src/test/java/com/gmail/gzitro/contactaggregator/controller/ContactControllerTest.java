package com.gmail.gzitro.contactaggregator.controller;

import com.gmail.gzitro.contactaggregator.model.Contact;
import com.gmail.gzitro.contactaggregator.service.ContactService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.ZonedDateTime;
import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ContactController.class)
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ContactService contactService;

    @Test
    void getAllContacts_ShouldReturnContacts() throws Exception {
        ZonedDateTime createdAt = ZonedDateTime.parse("2026-01-20T21:19:00Z");
        ZonedDateTime updatedAt = ZonedDateTime.parse("2026-01-20T21:20:00Z");
        Contact contact = new Contact(1L, "John Doe", "john@example.com", "KENECT_LABS", createdAt, updatedAt);
        when(contactService.getAllContacts()).thenReturn(Arrays.asList(contact));

        mockMvc.perform(get("/contacts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("John Doe"))
                .andExpect(jsonPath("$[0].email").value("john@example.com"))
                .andExpect(jsonPath("$[0].source").value("KENECT_LABS"))
                .andExpect(jsonPath("$[0].createdAt").value("2026-01-20T21:19:00.000Z"))
                .andExpect(jsonPath("$[0].updatedAt").value("2026-01-20T21:20:00.000Z"));
    }

    @Test
    void getAllContacts_ShouldReturnContactsWithMillisecondPrecision() throws Exception {
        ZonedDateTime createdAt = ZonedDateTime.parse("2026-01-20T21:19:00.123Z");
        ZonedDateTime updatedAt = ZonedDateTime.parse("2026-01-20T21:20:00.456Z");
        Contact contact = new Contact(1L, "John Doe", "john@example.com", "KENECT_LABS", createdAt, updatedAt);
        when(contactService.getAllContacts()).thenReturn(Arrays.asList(contact));

        mockMvc.perform(get("/contacts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("John Doe"))
                .andExpect(jsonPath("$[0].email").value("john@example.com"))
                .andExpect(jsonPath("$[0].source").value("KENECT_LABS"))
                .andExpect(jsonPath("$[0].createdAt").value("2026-01-20T21:19:00.123Z"))
                .andExpect(jsonPath("$[0].updatedAt").value("2026-01-20T21:20:00.456Z"));
    }
}
