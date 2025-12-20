package com.ars.backend.repository;

import com.ars.backend.model.Message;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends Neo4jRepository<Message, Long> {

    @Query("MATCH (u:User {email: $email})-[:WROTE]->(m:Message) RETURN m ORDER BY m.timestamp ASC")
    List<Message> findAllByUserEmail(String email);

    @Query("MATCH (u:User {email: $email}) CREATE (u)-[:WROTE]->(m:Message {prompt: $prompt, response: $response, timestamp: $timestamp}) RETURN m")
    Message createMessageForUser(String email, String prompt, String response, String timestamp);
}
