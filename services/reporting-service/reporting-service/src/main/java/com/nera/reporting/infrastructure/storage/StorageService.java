package com.nera.reporting.infrastructure.storage;

import com.nera.reporting.domain.exception.StorageException;
import jakarta.enterprise.context.ApplicationScoped;
import org.jboss.logging.Logger;

import java.util.HashMap;
import java.util.Map;

/**
 * Service de stockage des fichiers de rapport.
 *
 * Pour le MVP, on garde une implémentation en mémoire (HashMap).
 * Cela suffit pour tester l'API et le téléchargement de PDF via Swagger.
 *
 * Plus tard, on pourra remplacer cette implémentation par un stockage
 * sur disque (MinIO/S3, filesystem, etc.) sans changer le contrat.
 */
@ApplicationScoped
public class StorageService {

    private static final Logger LOG = Logger.getLogger(StorageService.class);

    private final Map<String, byte[]> storage = new HashMap<>();

    /**
     * Stocke un fichier et renvoie son "chemin" logique.
     */
    public String store(Object id, String fileName, byte[] data) {
        if (id == null || fileName == null || data == null) {
            throw new StorageException("Invalid storage parameters (id, fileName or data is null)");
        }

        String path = id.toString() + "/" + fileName;
        LOG.debugf("Storing file in memory at path: %s (size=%d bytes)", path, data.length);
        storage.put(path, data);
        return path;
    }

    /**
     * Charge un fichier depuis le stockage.
     */
    public byte[] load(String path) {
        byte[] data = storage.get(path);
        if (data == null) {
            throw new StorageException("File not found for path: " + path);
        }
        return data;
    }

    /**
     * Supprime un fichier du stockage.
     */
    public void delete(String path) {
        if (path == null) {
            return;
        }

        byte[] removed = storage.remove(path);
        if (removed == null) {
            LOG.debugf("No file found to delete for path: %s", path);
        } else {
            LOG.debugf("File deleted from memory for path: %s", path);
        }
    }
}