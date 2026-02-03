package com.defa.model;

public class StarshipRangeResponse {

    public String ship;
    public String range;

    public StarshipRangeResponse() {
    }

    public StarshipRangeResponse(String ship, String range) {
        this.ship = ship;
        this.range = range;
    }
}