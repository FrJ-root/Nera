package com.nera.consumption.api;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs. GET;
import jakarta.ws.rs. Path;
import jakarta.ws.rs. Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs. core.Response;
import java.time.LocalDateTime;
import java.util. HashMap;
import java. util.Map;

/**
 * CONTROLLER: HelloTestResource
 *
 * Endpoints de test:
 * - GET /api/v1/test/hello     → Hello World
 * - GET /api/v1/test/health    → Health check
 * - GET /api/v1/test/db        → Test connexion DB
 * - GET /api/v1/test/db/tables → Liste des tables
 * - GET /api/v1/test/info      → Infos du service
 */
@Path("/api/v1/test")
@Produces(MediaType.APPLICATION_JSON)
public class HelloTestResource {

    @Inject
    EntityManager entityManager;

    @GET
    @Path("/hello")
    public Response hello() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello from Consumption Service!");
        response.put("status", "OK");
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("service", "consumption-service");
        response.put("port", 8082);
        return Response.ok(response).build();
    }

    @GET
    @Path("/health")
    public Response health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "consumption-service");
        response.put("timestamp", LocalDateTime.now().toString());
        return Response.ok(response).build();
    }

    @GET
    @Path("/db")
    public Response testDatabase() {
        Map<String, Object> response = new HashMap<>();

        try {
            Object result = entityManager. createNativeQuery("SELECT 1").getSingleResult();
            Object version = entityManager.createNativeQuery("SELECT version()").getSingleResult();
            Object dbName = entityManager.createNativeQuery("SELECT current_database()").getSingleResult();

            response.put("status", "CONNECTED");
            response.put("database", dbName.toString());
            response.put("postgresVersion", version. toString());
            response.put("testQuery", "SELECT 1 = " + result. toString());
            response.put("message", "Database connection successful!");
            response.put("timestamp", LocalDateTime.now().toString());

            return Response.ok(response).build();

        } catch (Exception e) {
            response.put("status", "ERROR");
            response. put("message", "Database connection failed");
            response.put("error", e.getMessage());
            return Response.status(Response.Status.SERVICE_UNAVAILABLE).entity(response).build();
        }
    }

    @GET
    @Path("/db/tables")
    public Response listTables() {
        Map<String, Object> response = new HashMap<>();

        try {
            var tables = entityManager. createNativeQuery(
                            "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' ORDER BY table_name")
                    .getResultList();

            response.put("status", "OK");
            response. put("tableCount", tables.size());
            response.put("tables", tables);
            response.put("timestamp", LocalDateTime.now().toString());

            return Response. ok(response).build();

        } catch (Exception e) {
            response.put("status", "ERROR");
            response.put("error", e.getMessage());
            return Response.status(Response.Status.SERVICE_UNAVAILABLE).entity(response).build();
        }
    }

    @GET
    @Path("/info")
    public Response info() {
        Map<String, Object> response = new HashMap<>();
        response.put("name", "Consumption Service");
        response.put("version", "1.0.0-SNAPSHOT");
        response.put("description", "Service de collecte et stockage des donnees de consommation");
        response.put("author", "DEV 2");
        response.put("endpoints", new String[]{
                "POST /api/v1/consumption/ingest - Receive data from Agent",
                "GET  /api/v1/consumption/device/{id} - Consumption history",
                "GET  /api/v1/devices - List all devices",
                "GET  /api/v1/devices/{id} - Device details",
                "POST /api/v1/devices - Create device",
                "PUT  /api/v1/devices/{id} - Update device",
                "DELETE /api/v1/devices/{id} - Delete device"
        });
        return Response.ok(response).build();
    }
}