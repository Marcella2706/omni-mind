package com.omnimind.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/metrics")
@Produces(MediaType.APPLICATION_JSON)
public class MetricsResource {
    @GET
    public String getMetrics() {
        return "{\"status\": \"healthy\", \"active_agents\": 42, \"memory_usage\": \"1.2GB\"}";
    }
}