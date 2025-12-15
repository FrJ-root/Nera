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

@Path("/api/v1/test")
@Produces(MediaType.APPLICATION_JSON)
public class HelloTestResource {

    @Inject
    EntityManager entityManager;
    /**
     * GET /api/v1/test/hello
     * Simple hello world
     */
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
    /**
     * GET /api/v1/test/db
     * Test connexion base de données
     */
    @GET
    @Path("/db")
    public Response testDatabase() {
        Map<String, Object> response = new HashMap<>();

        try {
            // Test simple :  exécuter une requête SQL
            Object result = entityManager
                    .createNativeQuery("SELECT 1")
                    .getSingleResult();

            // Récupérer la version de PostgreSQL
            Object version = entityManager
                    .createNativeQuery("SELECT version()")
                    .getSingleResult();

            // Récupérer le nom de la base de données
            Object dbName = entityManager
                    .createNativeQuery("SELECT current_database()")
                    .getSingleResult();

            // Récupérer l'heure du serveur
            Object serverTime = entityManager
                    .createNativeQuery("SELECT NOW()")
                    .getSingleResult();

            response.put("status", "CONNECTED");
            response. put("database", dbName.toString());
            response.put("serverTime", serverTime. toString());
            response.put("postgresVersion", version. toString());
            response.put("testQuery", "SELECT 1 = " + result. toString());
            response.put("message", "✅ Connexion à la base de données réussie!");
            response.put("timestamp", LocalDateTime.now().toString());

            return Response.ok(response).build();

        } catch (Exception e) {
            response.put("status", "ERROR");
            response. put("message", "❌ Échec de connexion à la base de données");
            response.put("error", e.getMessage());
            response.put("errorType", e.getClass().getSimpleName());
            response.put("timestamp", LocalDateTime.now().toString());

            // Conseils de dépannage
            response.put("troubleshooting", new String[]{
                    "1. Vérifier que TimescaleDB est démarré:  docker ps",
                    "2. Vérifier le port:  5433",
                    "3. Vérifier les credentials dans application.properties",
                    "4. Vérifier que la base 'nera_consumption' existe"
            });

            return Response. status(Response.Status.SERVICE_UNAVAILABLE)
                    .entity(response)
                    .build();
        }
    }

    @GET
    @Path("/db/tables")
    public Response listTables() {
        Map<String, Object> response = new HashMap<>();

        try {
            var tables = entityManager
                    .createNativeQuery(
                            "SELECT table_name FROM information_schema.tables " +
                                    "WHERE table_schema = 'public' ORDER BY table_name")
                    .getResultList();

            response.put("status", "OK");
            response.put("tableCount", tables.size());
            response.put("tables", tables);
            response.put("timestamp", LocalDateTime.now().toString());

            return Response.ok(response).build();

        } catch (Exception e) {
            response.put("status", "ERROR");
            response. put("error", e.getMessage());

            return Response.status(Response.Status. SERVICE_UNAVAILABLE)
                    . entity(response)
                    .build();
        }
    }

}