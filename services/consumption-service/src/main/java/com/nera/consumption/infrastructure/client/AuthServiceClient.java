package com.nera.consumption.infrastructure.client;

import com.nera.consumption.api.dto.AuthValidationResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/api/v1/auth")
@RegisterRestClient(configKey = "auth-service-api")
public interface AuthServiceClient {

    @GET
    @Path("/validate-api-key")
    @Produces(MediaType.APPLICATION_JSON)
    AuthValidationResponse validateApiKey(@HeaderParam("X-API-Key") String apiKey);
}
