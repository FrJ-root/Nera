// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/domain/exception/ReportNotFoundException.java
// ═══════════════════════════════════════════════════════════════

package com.nera.reporting.domain.exception;

/**
 * Exception levée quand un rapport n'est pas trouvé
 */
public class ReportNotFoundException extends RuntimeException {

    public ReportNotFoundException(String message) {
        super(message);
    }

    public ReportNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}