package com.nera. consumption.domain.model;

/**
 * Statut d'un device
 *
 * ONLINE  = En ligne, connecté
 * OFFLINE = Hors ligne, déconnecté
 * IDLE    = En veille, peu d'activité
 * ACTIVE  = Actif, en cours d'utilisation
 */
public enum DeviceStatus {
    ONLINE,
    OFFLINE,
    IDLE,
    ACTIVE
}