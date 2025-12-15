package com.nera.reporting.api;

import jakarta.ws.rs. GET;
import jakarta.ws. rs.POST;
import jakarta. ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs. Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs. core.Response;

@Path("/api/v1/reports")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReportingResource {

    @GET
    public Response getReports() {
        return Response.ok()
                .entity("{\"message\": \"Reporting Service is running!\", \"status\": \"OK\"}")
                .build();
    }

    @GET
    @Path("/health")
    public Response health() {
        return Response.ok()
                .entity("{\"service\": \"reporting-service\", \"status\": \"UP\"}")
                .build();
    }
}