package com.defa.model;

public class SwapiStarship {

    public String name;
    public String length;
    public String hyperdrive_rating;
    public String MGLT;

    public SwapiStarship(String name, String length, String hyperdriveRating, String mglt) {
        this.name = name;
        this.length = length;
        this.hyperdrive_rating = hyperdriveRating;
        this.MGLT = mglt;
    }
}