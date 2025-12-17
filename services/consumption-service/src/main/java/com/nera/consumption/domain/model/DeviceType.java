package com.nera. consumption.domain.model;

/**
 * Types de devices supportés par NERA
 *
 * LAPTOP      = Ordinateur portable
 * DESKTOP     = Ordinateur de bureau
 * WORKSTATION = Station de travail (PC puissant)
 * SERVER      = Serveur
 * VIRTUAL_MACHINE = Machine virtuelle
 * OTHER       = Autre type
 */
public enum DeviceType {
    LAPTOP,
    DESKTOP,
    WORKSTATION,
    SERVER,
    VIRTUAL_MACHINE,
    OTHER
}