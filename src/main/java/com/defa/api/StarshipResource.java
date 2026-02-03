package com.defa.api;

import com.defa.model.StarshipRangeResponse;
import com.defa.service.StarshipRangeService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/starships")
public class StarshipResource {

    @Inject
    StarshipRangeService rangeService;

    @GET
    @Path("/range/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public StarshipRangeResponse getRange(@PathParam("id") int id) {
        return rangeService.calculateRange(id);
    }
}
