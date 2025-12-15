package com.nera.alerting.resource;

import com.nera.alerting.model.AlertRule;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.*;
import java.util.List;

@Path("/api/v1/alerts/rules")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlertRuleResource {

    @GET
    public List<AlertRule> list() {
        return AlertRule.listAll();
    }

    @POST
    @Transactional
    public Response create(AlertRule rule) {
        if (rule.enabled == null) rule.enabled = true;
        rule.persist();
        return Response.status(Response.Status.CREATED).entity(rule).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") String id) {
        AlertRule.delete("id", java.util.UUID.fromString(id));
        return Response.noContent().build();
    }
}