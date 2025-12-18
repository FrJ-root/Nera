package com.nera.consumption.api;

import com.nera. consumption.api.dto.DeviceDTO;
import com.nera.consumption.domain.service.DeviceService;
import jakarta.inject.Inject;
import jakarta.ws. rs.*;
import jakarta.ws.rs. core.MediaType;
import jakarta.ws.rs. core.Response;
import org.jboss.logging.Logger;
import java.util. UUID;

/**
 * CONTROLLER: DeviceResource
 *
 * Endpoints CRUD pour les devices:
 * - GET    /api/v1/devices           → Liste tous les devices
 * - GET    /api/v1/devices/{id}      → Détail d'un device
 * - POST   /api/v1/devices           → Créer un device
 * - PUT    /api/v1/devices/{id}      → Modifier un device
 * - DELETE /api/v1/devices/{id}      → Supprimer un device
 */
@Path("/api/v1/devices")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DeviceResource {

    private static final Logger LOG = Logger.getLogger(DeviceResource. class);

    @Inject
    DeviceService deviceService;

    /**
     * GET /api/v1/devices
     * GET /api/v1/devices? companyId=xxx
     *
     * Liste tous les devices ou les devices d'une entreprise
     */
    @GET
    public Response getAllDevices(@QueryParam("companyId") UUID companyId) {
        LOG.infof("📋 GET /devices | companyId=%s", companyId);

        if (companyId != null) {
            return Response.ok(deviceService.getDevicesByCompanyId(companyId)).build();
        }
        return Response.ok(deviceService.getAllDevices()).build();
    }

    /**
     * GET /api/v1/devices/{id}
     *
     * Récupère un device par son ID
     */
    @GET
    @Path("/{id}")
    public Response getDeviceById(@PathParam("id") UUID id) {
        LOG. infof("🔍 GET /devices/%s", id);

        return deviceService.getDeviceById(id)
                .map(device -> Response.ok(device).build())
                .orElseGet(() -> {
                    LOG. warnf("Device not found: %s", id);
                    return Response.status(Response.Status.NOT_FOUND)
                            .entity("{\"error\":  \"Device not found\"}")
                            . build();
                });
    }

    /**
     * POST /api/v1/devices
     *
     * Crée un nouveau device
     *
     * Body:
     * {
     *   "name": "PC-Zakaria",
     *   "hostname": "DESKTOP-ABC123",
     *   "osName":  "Windows 11",
     *   "deviceType": "LAPTOP",
     *   "userId": "uuid-user",
     *   "companyId":  "uuid-company"
     * }
     */
    @POST
    public Response createDevice(DeviceDTO.CreateDeviceRequest request) {
        LOG.infof("➕ POST /devices | name=%s", request.getName());

        try {
            // Validation basique
            if (request. getName() == null || request.getName().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Device name is required\"}")
                        .build();
            }
            if (request.getCompanyId() == null) {
                return Response.status(Response. Status.BAD_REQUEST)
                        .entity("{\"error\": \"Company ID is required\"}")
                        .build();
            }

            DeviceDTO created = deviceService.createDevice(request);

            return Response.status(Response.Status.CREATED).entity(created).build();

        } catch (Exception e) {
            LOG.errorf(e, "Error creating device");
            return Response. status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * PUT /api/v1/devices/{id}
     *
     * Met à jour un device existant
     */
    @PUT
    @Path("/{id}")
    public Response updateDevice(
            @PathParam("id") UUID id,
            DeviceDTO.CreateDeviceRequest request) {

        LOG.infof("✏️ PUT /devices/%s", id);

        return deviceService.updateDevice(id, request)
                .map(device -> Response.ok(device).build())
                .orElseGet(() -> {
                    LOG. warnf("Device not found for update: %s", id);
                    return Response.status(Response.Status.NOT_FOUND)
                            .entity("{\"error\": \"Device not found\"}")
                            .build();
                });
    }

    /**
     * DELETE /api/v1/devices/{id}
     *
     * Supprime un device
     */
    @DELETE
    @Path("/{id}")
    public Response deleteDevice(@PathParam("id") UUID id) {
        LOG.infof("🗑️ DELETE /devices/%s", id);

        if (deviceService.deleteDevice(id)) {
            return Response. noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"error\": \"Device not found\"}")
                .build();
    }
}