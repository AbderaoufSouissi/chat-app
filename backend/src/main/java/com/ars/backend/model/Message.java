package com.ars.backend.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;

@Node("Message")
@Data
public class Message {
    @Id
    @GeneratedValue
    private Long id;
    private String prompt;
    private String response;
    private LocalDateTime timestamp;


    private String uiType;

    @Relationship(type = "WROTE", direction = Relationship.Direction.INCOMING)
    private User user;
}
