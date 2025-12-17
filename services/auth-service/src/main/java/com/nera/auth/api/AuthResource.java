package com.nera.auth. api;

import com.nera. auth.api.dto.*;
import com.nera.auth.domain.service.AuthService;
import jakarta.inject.Inject;
import jakarta. validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.annotation.security.PermitAll;
import org.jboss.logging.Logger;

@Path("/api/v1/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    private static final Logger LOG = Logger.getLogger(AuthResource.class);

    @Inject
    AuthService authService;

    @POST
    @Path("/register")
    public Response register(@Valid RegisterRequest request) {
        try {
            RegisterResponse response = authService.register(request);
            LOG.infof("Registration successful for:  %s", request.getEmail());
            return Response.ok(response).status(Response.Status.CREATED).build();
        } catch (Exception e) {
            LOG.errorf("Registration failed: %s", e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(e.getMessage()))
                    . build();
        }
    }

    @POST
    @Path("/login")
    public Response login(@Valid LoginRequest request, @Context HttpHeaders headers) {
        try {
            String userAgent = headers.getHeaderString("User-Agent");
            String ipAddress = headers.getHeaderString("X-Forwarded-For");
            if (ipAddress == null) {
                ipAddress = "unknown";
            }

            LoginResponse response = authService. login(request, userAgent, ipAddress);
            LOG.infof("Login successful for: %s", request.getEmail());
            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf("Login failed: %s", e.getMessage());
            return Response. status(Response.Status. UNAUTHORIZED)
                    .entity(new ErrorResponse(e.getMessage()))
                    . build();
        }
    }

    @GET
    @Path("/validate")
    @PermitAll
    public Response validate(@HeaderParam("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return Response.status(Response.Status. UNAUTHORIZED)
                        .entity(new ErrorResponse("Missing or invalid token"))
                        .build();
            }

            String token = authHeader.substring(7);

            LOG.infof("Token: %s", token);

            ValidateResponse response = authService.validate(token);

            LOG.infof("Response: %s, Validation: %s", response, response.getValid());

            if (!response.getValid()) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(response)
                        .build();
            }

            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf("Validation failed: %s", e.getMessage());
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(new ErrorResponse("Token validation failed"))
                    .build();
        }
    }

    @GET
    @Path("/validate-api-key")
    public Response validateApiKey(@HeaderParam("X-API-Key") String apiKey) {
        try {
            if (apiKey == null || apiKey.isEmpty()) {
                return Response.status(Response.Status. UNAUTHORIZED)
                        .entity(ApiKeyValidateResponse.builder()
                                .valid(false)
                                .error("Missing API key")
                                .build())
                        .build();
            }

            ApiKeyValidateResponse response = authService.validateApiKey(apiKey);

            if (!response.getValid()) {
                return Response.status(Response.Status. UNAUTHORIZED)
                        .entity(response)
                        .build();
            }

            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf("API key validation failed: %s", e.getMessage());
            return Response.status(Response.Status. UNAUTHORIZED)
                    .entity(ApiKeyValidateResponse.builder()
                            .valid(false)
                            .error("Invalid or expired API key")
                            .build())
                    . build();
        }
    }

    @POST
    @Path("/refresh")
    public Response refreshToken(@Valid RefreshTokenRequest request) {
        try {
            LoginResponse response = authService.refreshToken(request.getRefreshToken());
            LOG.infof("Token refreshed successfully");
            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf("Token refresh failed: %s", e.getMessage());
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(new ErrorResponse(e.getMessage()))
                    .build();
        }
    }

    @GET
    @Path("/me")
    @PermitAll
    public Response me(@HeaderParam("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(new ErrorResponse("Missing or invalid token"))
                        .build();
            }

            String token = authHeader.substring(7);
            UserDto user = authService.getUserProfile(token);
            return Response.ok(user).build();
        } catch (Exception e) {
            LOG.errorf("Get user profile failed: %s", e.getMessage());
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(new ErrorResponse("Invalid token"))
                    .build();
        }
    }
}