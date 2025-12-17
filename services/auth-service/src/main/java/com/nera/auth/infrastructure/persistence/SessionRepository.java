package com. nera.auth.infrastructure.persistence;

import com.nera. auth.domain.model.Session;
import io.quarkus. hibernate.orm.panache.PanacheRepository;
import jakarta. enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class SessionRepository implements PanacheRepository<Session> {

    public Optional<Session> findByRefreshToken(String refreshToken) {
        return find("refreshToken", refreshToken).firstResultOptional();
    }

    public Optional<Session> findActiveByRefreshToken(String refreshToken) {
        return find("refreshToken = ?1 and active = true", refreshToken).firstResultOptional();
    }

    public void invalidateUserSessions(String userId) {
        update("active = false where user.id = ?1", userId);
    }
}