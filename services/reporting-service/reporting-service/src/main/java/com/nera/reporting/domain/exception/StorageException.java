// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/domain/exception/StorageException.java
// ═══════════════════════════════════════════════════════════════

package com.nera.reporting.domain.exception;

/**
 * Exception levée lors d'une erreur de stockage de fichier
 */
public class StorageException extends RuntimeException {

    public StorageException(String message) {
        super(message);
    }

    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }
}