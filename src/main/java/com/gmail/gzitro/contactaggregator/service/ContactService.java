package com.gmail.gzitro.contactaggregator.service;

import com.gmail.gzitro.contactaggregator.model.Contact;
import org.springframework.stereotype.Service;

import javax.net.ssl.SSLException;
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
        // Real API call \- first page only (no pagination params yet)
        org.springframework.web.reactive.function.client.WebClient webClient =
                org.springframework.web.reactive.function.client.WebClient.builder()
                        .clientConnector(new org.springframework.http.client.reactive.ReactorClientHttpConnector(
                                reactor.netty.http.client.HttpClient.create()
                                        .secure(ssl -> {
                                            try {
                                                ssl.sslContext(
                                                        io.netty.handler.ssl.SslContextBuilder.forClient()
                                                                .trustManager(io.netty.handler.ssl.util.InsecureTrustManagerFactory.INSTANCE).build()
                                                );
                                            } catch (SSLException e) {
                                                throw new RuntimeException(e);
                                            }
                                        })
                        ))                        .baseUrl("https://candidate-challenge-api-489237493095.uscentral1.run.app")

                        .defaultHeader(org.springframework.http.HttpHeaders.AUTHORIZATION, "Bearer J7ybt6jv6pdJ4gyQP9gNonsY")
                        .build();

        return webClient.get()
                .uri("/api/v1/contacts")
                .retrieve()
                .bodyToFlux(Contact.class)
                .collectList()
                .block();
    }
}
