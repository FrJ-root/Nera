package com.nera.ai.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1/ai")
public class AiRootResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "NERA AI Service: Ready for Analysis";
    }
}