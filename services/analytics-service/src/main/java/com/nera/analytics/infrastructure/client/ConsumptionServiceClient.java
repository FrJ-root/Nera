package com.nera.analytics.infrastructure.client;

import com.nera.analytics.infrastructure.client.dto.DeviceProfileDto;
import io.smallrye.common.annotation.Blocking;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import java.util.UUID;

@Path("/api/v1")
@RegisterRestClient(configKey = "consumption-api")
public interface ConsumptionServiceClient {

    @GET
    @Path("/devices/{deviceId}")
    @Blocking // Important car on est dans un thread Kafka
    DeviceProfileDto getDeviceProfile(@PathParam("deviceId") UUID deviceId);
}