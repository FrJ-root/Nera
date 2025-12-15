package com. nera.consumption. domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "devices")
public class Device extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(name = "name", nullable = false)
    public String name;
//
//    @Column(name = "type")
//    public String type;
//
//    @Column(name = "user_id", nullable = false)
//    public UUID userId;
//
//    @Column(name = "company_id", nullable = false)
//    public UUID companyId;
//
//    @Column(name = "api_key", unique = true)
//    public String apiKey;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "status")
//    public DeviceStatus status = DeviceStatus. INACTIVE;
//
//    @Column(name = "last_seen")
//    public LocalDateTime lastSeen;
//
//    @Column(name = "eco_score")
//    public Double ecoScore;
//
//    @ManyToOne(fetch = FetchType. LAZY)
//    @JoinColumn(name = "profile_id")
//    public JobProfile profile;
//
//    @Column(name = "created_at")
//    public LocalDateTime createdAt;

//    @Column(name = "updated_at")
//    public LocalDateTime updatedAt;
//
//    public Device() {
//        this.createdAt = LocalDateTime.now();
//        this.updatedAt = LocalDateTime.now();
//        this.status = DeviceStatus. INACTIVE;
//    }
//
//    @PreUpdate
//    public void preUpdate() {
//        this.updatedAt = LocalDateTime.now();
//    }
//
//    public enum DeviceStatus {
//        ACTIVE, INACTIVE, OFFLINE
//    }
}