package com.gmail.gzitro.contactaggregator.service;

import com.gmail.gzitro.contactaggregator.model.Contact;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    private static final String DEFAULT_SOURCE = "KENECT_LABS";
    private static final String PAGE_PARAM = "page";
    private static final String TOTAL_PAGES_HEADER = "total-pages";

    private final WebClient webClient;

    private final String contactsPath;

    public ContactService(WebClient webClient, @Value("${api.contacts.path:/api/v1/contacts}") String contactsPath) {
        this.webClient = webClient;
        this.contactsPath = contactsPath;
    }

    public List<Contact> getAllContacts() {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path(contactsPath).queryParam(PAGE_PARAM, 1).build())
                .exchangeToMono(response -> {
                    List<String> totalPagesHeader = response.headers().header(TOTAL_PAGES_HEADER);
                    int totalPages = totalPagesHeader.isEmpty() ? 1 : Integer.parseInt(totalPagesHeader.get(0));
                    return response.bodyToFlux(Contact.class)
                            .map(contact -> {
                                if (contact.getSource() == null) {
                                    contact.setSource(DEFAULT_SOURCE);
                                }
                                return contact;
                            })
                            .collectList()
                            .flatMap(firstPageContacts -> {
                                if (totalPages <= 1) {
                                    return Mono.just(firstPageContacts);
                                }
                                return Flux.range(2, totalPages - 1)
                                        .flatMap(page -> fetchContactsFromApiReactive(page).collectList())
                                        .collectList()
                                        .map(otherPagesResults -> {
                                            List<Contact> allContacts = new ArrayList<>(firstPageContacts);
                                            otherPagesResults.forEach(allContacts::addAll);
                                            return allContacts;
                                        });
                            });
                })
                .block();
    }

    private Flux<Contact> fetchContactsFromApiReactive(int page) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path(contactsPath).queryParam(PAGE_PARAM, page).build())
                .retrieve()
                .bodyToFlux(Contact.class)
                .map(contact -> {
                    if (contact.getSource() == null) {
                        contact.setSource(DEFAULT_SOURCE);
                    }
                    return contact;
                });
    }
}
