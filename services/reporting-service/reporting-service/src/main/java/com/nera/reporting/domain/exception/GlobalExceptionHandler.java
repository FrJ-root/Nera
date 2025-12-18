// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/domain/exception/GlobalExceptionHandler.java
// ═══════════════════════════════════════════════════════════════

package com.nera.reporting.domain.exception;

import com.nera.reporting.domain.exception.ReportGenerationException;
import com.nera.reporting.domain.exception.ReportNotFoundException;
import com.nera.reporting.domain.exception.StorageException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire global des exceptions pour l'API REST
 */
@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {

    private static final Logger LOG = Logger.getLogger(GlobalExceptionHandler.class);

    @Override
    public Response toResponse(Exception e) {
        LOG.error("❌ Exception caught:", e);

        // Rapport non trouvé
        if (e instanceof ReportNotFoundException) {
            return buildErrorResponse(Response.Status.NOT_FOUND, e.getMessage());
        }

        // Erreur de génération ou stockage
        if (e instanceof ReportGenerationException || e instanceof StorageException) {
            return buildErrorResponse(Response.Status.INTERNAL_SERVER_ERROR, e.getMessage());
        }

        // État invalide (ex: télécharger un rapport pas encore prêt)
        if (e instanceof IllegalStateException) {
            return buildErrorResponse(Response.Status.BAD_REQUEST, e.getMessage());
        }

        // Argument invalide
        if (e instanceof IllegalArgumentException) {
            return buildErrorResponse(Response.Status.BAD_REQUEST, e.getMessage());
        }

        // Erreur générique
        return buildErrorResponse(
                Response.Status.INTERNAL_SERVER_ERROR,
                "Internal server error: " + e.getMessage()
        );
    }

    /**
     * Construit une réponse d'erreur JSON standardisée
     */
    private Response buildErrorResponse(Response.Status status, String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now().toString());
        error.put("status", status.getStatusCode());
        error.put("error", status.getReasonPhrase());
        error.put("message", message);
        return Response.status(status).entity(error).build();
    }
}