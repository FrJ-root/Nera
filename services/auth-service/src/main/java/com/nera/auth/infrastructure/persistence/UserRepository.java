package com.nera.auth.infrastructure.persistence;

import com.nera.auth.domain.model.User;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {

    public Optional<User> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }

    public Optional<User> findByEmailAndActive(String email, Boolean active) {
        return find("email = ? 1 and active = ?2", email, active).firstResultOptional();
    }

    public Optional<User> findByApiKey(String apiKey) {
        return find("apiKey", apiKey).firstResultOptional();
    }

    public boolean existsByEmail(String email) {
        return count("email", email) > 0;
    }
}