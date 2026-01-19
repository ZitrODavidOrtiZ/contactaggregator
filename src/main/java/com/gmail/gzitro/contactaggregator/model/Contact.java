package com.gmail.gzitro.contactaggregator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contact {
    private Long id;
    private String name;
    private String email;
    private String source;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
