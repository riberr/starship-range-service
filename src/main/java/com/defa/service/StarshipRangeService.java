package com.defa.service;

import com.defa.client.SwapiClient;
import com.defa.model.StarshipRangeResponse;
import com.defa.model.SwapiStarship;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Singleton
public class StarshipRangeService {

    @Inject
    @RestClient
    SwapiClient swapiClient;

    public StarshipRangeResponse calculateRange(int id) {
        SwapiStarship ship = swapiClient.getStarship(id);

        double length = Double.parseDouble(ship.length);
        double hyperdriveRating = Double.parseDouble(ship.hyperdrive_rating);
        double mglt = Double.parseDouble(ship.MGLT);

        double range = (mglt * mglt) / length * hyperdriveRating;

        return new StarshipRangeResponse(
                ship.name,
                String.valueOf((long) range) // drop the fractional part
        );
    }
}