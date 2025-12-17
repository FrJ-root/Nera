package com.nera.analytics.api;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Tests E2E pour AnalyticsResource (REST API)
 * Ces tests vérifient les endpoints REST exposés par le service analytics
 */
@QuarkusTest
class AnalyticsResourceE2ETest {

    // ═══════════════════════════════════════════════════════════════
    // TESTS ENDPOINT: GET /api/v1/analytics/eco-score/device/{deviceId}
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("GET /eco-score/device - retourne liste vide pour device inconnu")
    void getDeviceScores_unknownDevice_returnsEmptyList() {
        UUID unknownDeviceId = UUID.randomUUID();

        given()
                .pathParam("deviceId", unknownDeviceId)
                .when()
                .get("/api/v1/analytics/eco-score/device/{deviceId}")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("$", hasSize(0));
    }

    @Test
    @DisplayName("GET /eco-score/device - UUID valide retourne 200")
    void getDeviceScores_validUuid_returns200() {
        UUID deviceId = UUID.fromString("11111111-1111-1111-1111-111111111111");

        given()
                .pathParam("deviceId", deviceId)
                .when()
                .get("/api/v1/analytics/eco-score/device/{deviceId}")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS ENDPOINT: GET /api/v1/analytics/carbon/company
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("GET /carbon/company - sans companyId retourne 400 Bad Request")
    void getCarbonFootprint_noCompanyId_returns400() {
        given()
                .when()
                .get("/api/v1/analytics/carbon/company")
                .then()
                .statusCode(400);
    }

    @Test
    @DisplayName("GET /carbon/company - avec companyId retourne 200 et structure correcte")
    void getCarbonFootprint_withCompanyId_returns200WithCorrectStructure() {
        UUID companyId = UUID.randomUUID();

        given()
                .queryParam("companyId", companyId)
                .when()
                .get("/api/v1/analytics/carbon/company")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("period", notNullValue())
                .body("totalKwh", notNullValue())
                .body("totalKgCO2", notNullValue())
                .body("vsLastMonth", notNullValue());
    }

    @Test
    @DisplayName("GET /carbon/company - avec période spécifique")
    void getCarbonFootprint_withPeriod_usesSpecifiedPeriod() {
        UUID companyId = UUID.randomUUID();
        String period = "2025-12";

        given()
                .queryParam("companyId", companyId)
                .queryParam("period", period)
                .when()
                .get("/api/v1/analytics/carbon/company")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("period", equalTo(period));
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS ENDPOINT: POST /api/v1/analytics/debug/trigger-ranking
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("POST /debug/trigger-ranking - retourne 200 avec message success")
    void triggerRanking_returns200WithSuccessMessage() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .post("/api/v1/analytics/debug/trigger-ranking")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("status", equalTo("success"))
                .body("message", containsString("triggered successfully"))
                .body("timestamp", notNullValue());
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS HEALTH & SWAGGER
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("GET /q/health - health check retourne UP")
    void healthCheck_returnsUp() {
        given()
                .when()
                .get("/q/health")
                .then()
                .statusCode(200)
                .body("status", equalTo("UP"));
    }

    @Test
    @DisplayName("GET /q/openapi - OpenAPI spec accessible")
    void openApiSpec_isAccessible() {
        given()
                .when()
                .get("/q/openapi")
                .then()
                .statusCode(200);
    }

    @Test
    @DisplayName("GET /q/swagger-ui - Swagger UI accessible")
    void swaggerUi_isAccessible() {
        given()
                .when()
                .get("/q/swagger-ui")
                .then()
                .statusCode(anyOf(is(200), is(301), is(302))); // Peut rediriger
    }
}
