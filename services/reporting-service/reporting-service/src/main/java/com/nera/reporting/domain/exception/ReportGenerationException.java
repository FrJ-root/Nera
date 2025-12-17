// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/domain/exception/ReportGenerationException.java
// ═══════════════════════════════════════════════════════════════

package com.nera.reporting.domain.exception;

/**
 * Exception levée lors d'une erreur de génération de rapport
 */
public class ReportGenerationException extends RuntimeException {

    public ReportGenerationException(String message) {
        super(message);
    }

    public ReportGenerationException(String message, Throwable cause) {
        super(message, cause);
    }
}