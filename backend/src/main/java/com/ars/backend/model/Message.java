package com.ars.backend.model;

import lombok.*;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;

@Node("Message")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Message {
    @Id
    @GeneratedValue
    private Long id;
    private String prompt;
    private String response;
    private LocalDateTime timestamp;

    @Relationship(type = "WROTE", direction = Relationship.Direction.INCOMING)
    private User user;
}
