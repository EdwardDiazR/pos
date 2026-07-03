package com.cafeteria.pos.modules.business.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.List;


@Builder
@Getter
@Setter
public class Business {

    private Long id;
    private String displayName;
    private String legalName;
    private String email;
    private Instant createdAt;
    private Instant lastUpdatedAt;
    private String country;
    private String city;
    private String address;

    List<Branch> branches;
}
