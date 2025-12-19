package com.ars.backend.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("User")
@Data
public class User {
    @Id
    @GeneratedValue
    private Long id;
    private String email;
    private String passwordHash;

    @Relationship(type = "HAS_SESSION", direction = Relationship.Direction.OUTGOING)
    private RefreshToken refreshToken;
}

