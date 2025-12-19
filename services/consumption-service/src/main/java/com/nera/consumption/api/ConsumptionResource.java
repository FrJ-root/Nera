package com.nera.consumption.api;

import com.nera.consumption.api.dto.IngestRequest;
import com.nera.consumption.api.dto.IngestResponse;
import com.nera.consumption.domain.service.DeviceService;
import com.nera.consumption.domain.service.IngestionService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * CONTROLLER: ConsumptionResource
 *
 * Endpoints:
 * - POST /api/v1/consumption/ingest → Reçoit les données de l'Agent
 * - GET /api/v1/consumption/device/{id} → Historique de consommation
 * - GET /api/v1/consumption/health → Health check
 *
 * C'est l'API principale appelée par l'Agent Shell (DEV 1)
 */
@Path("/api/v1/consumption")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ConsumptionResource {

    private static final Logger LOG = Logger.getLogger(ConsumptionResource.class);

    @Inject
    IngestionService ingestionService;

    @Inject
    DeviceService deviceService;

    @Inject
    @org.eclipse.microprofile.rest.client.inject.RestClient
    com.nera.consumption.infrastructure.client.AuthServiceClient authClient;

    /**
     * POST /api/v1/consumption/ingest
     *
     * Endpoint principal appelé par l'Agent Shell pour envoyer les données.
     *
     * Headers attendus:
     * - X-API-Key: clé API pour authentification (validée par DEV 1)
     * - X-Device-ID: ID du device qui envoie les données
     *
     * Body: IngestRequest (CPU, RAM, Power, Applications)
     *
     * Response: IngestResponse (status, recordId, energyKwh)
     */
    @POST
    @Path("/ingest")
    public Response ingest(
            @HeaderParam("X-API-Key") String apiKey,
            @HeaderParam("X-Device-ID") String deviceIdHeader,
            IngestRequest request) {

        LOG.infof("📥 POST /ingest received | Device:  %s | API Key: %s",
                deviceIdHeader, apiKey != null ? "present" : "missing");

        try {
            // ============================================
            // VALIDATION DE L'API KEY
            // ============================================
            if (apiKey == null || apiKey.isEmpty()) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(IngestResponse.error("Missing API key"))
                        .build();
            }

            com.nera.consumption.api.dto.AuthValidationResponse validation = authClient.validateApiKey(apiKey);

            if (validation == null || !Boolean.TRUE.equals(validation.getValid())) {
                LOG.warnf("❌ Invalid API Key: %s", apiKey);
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(IngestResponse.error("Invalid API key"))
                        .build();
            }

            UUID deviceId = UUID.fromString(validation.getDeviceId());
            UUID companyId = UUID.fromString(validation.getCompanyId());

            LOG.infof("🔑 Auth successful | Device: %s | Company: %s", deviceId, companyId);

            // ============================================
            // TRAITEMENT DES DONNÉES
            // ============================================
            IngestResponse response = ingestionService.ingestData(request, deviceId, companyId);

            // ============================================
            // RÉPONSE
            // ============================================
            if ("accepted".equals(response.getStatus())) {
                LOG.infof("✅ Ingest successful | Record:  %s | Energy: %.6f kWh | Apps: %d",
                        response.getRecordId(), response.getEnergyKwh(), response.getApplicationsCount());
                return Response.status(Response.Status.ACCEPTED).entity(response).build();
            } else {
                LOG.warnf("⚠️ Ingest failed:  %s", response.getMessage());
                return Response.status(Response.Status.BAD_REQUEST).entity(response).build();
            }

        } catch (Exception e) {
            LOG.errorf(e, "❌ Error processing ingest request");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(IngestResponse.error("Internal server error:  " + e.getMessage()))
                    .build();
        }
    }

    /**
     * GET /api/v1/consumption/devices
     *
     * Liste tous les terminaux enregistrés pour une entreprise.
     */
    @GET
    @Path("/devices")
    public Response getDevices(@QueryParam("companyId") UUID companyId) {
        LOG.infof("📱 GET /consumption/devices | companyId=%s", companyId);
        // Simulation d'une liste dynamique
        // En vrai: return deviceService.getDevicesByCompany(companyId);
        return Response.ok(List.of(
                new DeviceSummary(UUID.randomUUID(), "PC-DEV-001", "Julie P.", "Tech", "Dev", "A", 92, 32, "On"),
                new DeviceSummary(UUID.randomUUID(), "PC-DEV-002", "Marc L.", "Tech", "Dev", "B+", 78, 45, "On"),
                new DeviceSummary(UUID.randomUUID(), "PC-DEV-003", "Pierre K.", "Tech", "Dev", "B", 71, 68, "Idle"),
                new DeviceSummary(UUID.randomUUID(), "PC-DEV-042", "Alex C.", "Tech", "Dev", "D", 35, 180, "Alrt")))
                .build();
    }

    /**
     * GET /api/v1/consumption/device/{deviceId}/details
     */
    @GET
    @Path("/device/{deviceId}/details")
    public Response getDeviceDetails(@PathParam("deviceId") UUID deviceId) {
        LOG.infof("🔍 GET /consumption/device/%s/details", deviceId);
        // Simulation de détails complets
        return Response.ok(new DeviceDetails(
                deviceId, "PC-DEV-001", "Julie Petit", "Tech", "Développeur",
                "Laptop Dell XPS 15", "Windows 11 Pro", "192.168.1.42", "15/01/2025")).build();
    }

    public static class DeviceSummary {
        public UUID id;
        public String name;
        public String user;
        public String dept;
        public String profile;
        public String score;
        public Integer scoreVal;
        public Integer power;
        public String status;

        public DeviceSummary(UUID id, String name, String user, String dept, String profile, String score,
                Integer scoreVal, Integer power, String status) {
            this.id = id;
            this.name = name;
            this.user = user;
            this.dept = dept;
            this.profile = profile;
            this.score = score;
            this.scoreVal = scoreVal;
            this.power = power;
            this.status = status;
        }
    }

    public static class DeviceDetails {
        public UUID id;
        public String name;
        public String user;
        public String dept;
        public String profile;
        public String type;
        public String os;
        public String ip;
        public String registeredDate;

        public DeviceDetails(UUID id, String name, String user, String dept, String profile, String type, String os,
                String ip, String registeredDate) {
            this.id = id;
            this.name = name;
            this.user = user;
            this.dept = dept;
            this.profile = profile;
            this.type = type;
            this.os = os;
            this.ip = ip;
            this.registeredDate = registeredDate;
        }
    }

    /**
     * GET /api/v1/consumption/device/{deviceId}
     *
     * Récupère l'historique de consommation d'un device.
     *
     * Query params:
     * - start: date de début (ISO format)
     * - end: date de fin (ISO format)
     *
     * Exemple: /consumption/device/uuid-123?
     * start=2025-12-01T00:00:00&end=2025-12-15T23:59:59
     */
    @GET
    @Path("/device/{deviceId}")
    public Response getDeviceConsumption(
            @PathParam("deviceId") UUID deviceId,
            @QueryParam("start") String startStr,
            @QueryParam("end") String endStr) {

        LOG.infof("📊 GET /consumption/device/%s | start=%s | end=%s", deviceId, startStr, endStr);

        try {
            // Parser les dates (défaut: 7 derniers jours)
            LocalDateTime start = startStr != null ? LocalDateTime.parse(startStr) : LocalDateTime.now().minusDays(7);
            LocalDateTime end = endStr != null ? LocalDateTime.parse(endStr) : LocalDateTime.now();

            var history = deviceService.getDeviceConsumptionHistory(deviceId, start, end);

            return Response.ok(history).build();

        } catch (Exception e) {
            LOG.errorf(e, "Error fetching consumption history for device %s", deviceId);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * GET /api/v1/consumption/health
     *
     * Health check endpoint
     */
    @GET
    @Path("/health")
    public Response health() {
        return Response.ok("{\"status\": \"UP\", \"service\": \"consumption-service\"}").build();
    }
}