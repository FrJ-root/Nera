package com.nera.consumption.domain.model;

/**
 * Catégories d'applications
 *
 * DEVELOPMENT   = IDE, éditeurs de code (VS Code, IntelliJ)
 * BROWSER       = Navigateurs web (Chrome, Firefox)
 * COMMUNICATION = Apps de communication (Slack, Teams, Discord)
 * OFFICE        = Suite bureautique (Word, Excel)
 * MEDIA         = Lecteurs média (VLC, Spotify)
 * GAMING        = Jeux vidéo
 * SYSTEM        = Apps système (Explorer, Task Manager)
 * DATABASE      = Outils de base de données (pgAdmin, DBeaver)
 * VIRTUALIZATION = VMs et conteneurs (Docker, VirtualBox)
 * OTHER         = Autres applications
 */
public enum ApplicationCategory {
    DEVELOPMENT,
    BROWSER,
    COMMUNICATION,
    OFFICE,
    MEDIA,
    GAMING,
    SYSTEM,
    DATABASE,
    VIRTUALIZATION,
    OTHER
}