package br.com.NoctisTI.Invecta.entity;

import org.springframework.data.mongodb.core.mapping.Field;

public class GeoLocation {

    @Field("latitude")
    private double latitude;

    @Field("longitude")
    private double longitude;

    // Construtores
    public GeoLocation() {}

    public GeoLocation(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters e Setters
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
