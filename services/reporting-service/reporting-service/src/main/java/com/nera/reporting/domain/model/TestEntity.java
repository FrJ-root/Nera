package com. nera.reporting.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "test_entity")
public class TestEntity extends PanacheEntity {

    public String name;
    public String description;

    // Constructeur par défaut (requis par JPA)
    public TestEntity() {
    }

    // Constructeur avec paramètres
    public TestEntity(String name, String description) {
        this.name = name;
        this.description = description;
    }
}