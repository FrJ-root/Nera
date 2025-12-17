package com.nera.auth.infrastructure.persistence;

import com.nera.auth.domain.model.Company;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class CompanyRepository implements PanacheRepository<Company> {

    public Optional<Company> findByName(String name) {
        return find("name", name).firstResultOptional();
    }

    public Optional<Company> findByNameAndActive(String name, Boolean active) {
        return find("name = ? 1 and active = ?2", name, active).firstResultOptional();
    }

    public boolean existsByName(String name) {
        return count("name", name) > 0;
    }
}