package com.nera.alerting.resource;

import com.nera.alerting.model.enums.AlertStatus;
import jakarta.transaction.Transactional;
import com.nera.alerting.model.Alert;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.*;
import java.util.List;
import java.util.UUID;

@Path("/api/v1/alerts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlertResource {

    @GET
    public List<Alert> getActiveAlerts() {
        return Alert.list("status != ?1", AlertStatus.RESOLVED);
    }

    @PUT
    @Path("/{id}/acknowledge")
    @Transactional
    public Alert acknowledge(@PathParam("id") String id) {
        Alert alert = Alert.findById(UUID.fromString(id));
        if (alert != null) {
            alert.acknowledge();
        }
        return alert;
    }

    @PUT
    @Path("/{id}/resolve")
    @Transactional
    public Alert resolve(@PathParam("id") String id) {
        Alert alert = Alert.findById(UUID.fromString(id));
        if (alert != null) {
            alert.resolve();
        }
        return alert;
    }
}