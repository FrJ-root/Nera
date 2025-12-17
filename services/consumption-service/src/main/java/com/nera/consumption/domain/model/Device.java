package com.nera.consumption.domain. model;

import io.quarkus. hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java. util.UUID;

/**
 * ENTITY: Device
 *
 * Représente un ordinateur/serveur enregistré dans NERA.
 * Chaque PC qui envoie des données a un enregistrement Device.
 *
 * TABLE:  devices
 */
@Entity
@Table(name = "devices")
public class Device extends PanacheEntityBase {

    /**
     * Identifiant unique du device (UUID)
     */
    @Id
    @GeneratedValue(strategy = GenerationType. UUID)
    public UUID id;

    /**
     * Nom du device (ex: "PC-Zakaria", "Serveur-Production")
     */
    @Column(name = "name", nullable = false)
    public String name;

    /**
     * Nom d'hôte de la machine (ex: "DESKTOP-ABC123")
     */
    @Column(name = "hostname")
    public String hostname;

    /**
     * Système d'exploitation (ex: "Windows 11", "Ubuntu 22.04")
     */
    @Column(name = "os_name")
    public String osName;

    /**
     * Type de device (LAPTOP, DESKTOP, SERVER, etc.)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "device_type")
    public DeviceType deviceType;

    /**
     * Statut actuel du device (ONLINE, OFFLINE, ACTIVE, IDLE)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "device_status")
    public DeviceStatus deviceStatus;

    /**
     * Dernière fois que le device a envoyé des données
     */
    @Column(name = "last_seen")
    public LocalDateTime lastSeen;

    /**
     * ID de l'utilisateur propriétaire du device
     */
    @Column(name = "user_id")
    public UUID userId;

    /**
     * ID de l'entreprise à laquelle appartient le device
     */
    @Column(name = "company_id", nullable = false)
    public UUID companyId;

    /**
     * Profil de travail associé (optionnel)
     */
    @ManyToOne(fetch = FetchType. LAZY)
    @JoinColumn(name = "profile_id")
    public JobProfile profile;

    /**
     * Date de création de l'enregistrement
     */
    @Column(name = "created_at")
    public LocalDateTime createdAt;

    /**
     * Date de dernière modification
     */
    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    /**
     * Constructeur par défaut
     */
    public Device() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.deviceStatus = DeviceStatus.OFFLINE;
    }

    /**
     * Appelé automatiquement avant chaque mise à jour
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}