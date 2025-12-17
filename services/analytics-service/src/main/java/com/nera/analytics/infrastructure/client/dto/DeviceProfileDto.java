package com.nera.analytics.infrastructure.client.dto;

import java.util.UUID;

// Représente le JSON reçu de GET /api/v1/devices/{id}
public class DeviceProfileDto {
    public UUID id;
    public String name;
    public Profile profile;

    public static class Profile {
        public double expectedPowerWatts;
    }
}

