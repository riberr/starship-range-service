package com.defa.client;

import com.defa.model.SwapiStarship;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "swapi")
public interface SwapiClient {
    @GET
    @Path("/starships/{id}")
    SwapiStarship getStarship(@PathParam("id") int id);
}