package com.ars.backend.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

import java.time.Instant;

@Node("RefreshToken")
@Data
public class RefreshToken {
    @Id
    @GeneratedValue
    private Long id;
    private String token;
    private Instant expiryDate;
}

