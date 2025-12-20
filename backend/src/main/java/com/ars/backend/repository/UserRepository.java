package com.ars.backend.repository;

import com.ars.backend.model.User;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends Neo4jRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findByRefreshToken(String refreshToken);

    @Query("MATCH (u:User {email: $email}) SET u.refreshToken = $refreshToken RETURN u")
    User updateRefreshToken(String email, String refreshToken);
}
