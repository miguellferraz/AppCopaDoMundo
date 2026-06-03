package com.example.appcopadomundo.models;

import java.io.Serializable;

public class Stadium implements Serializable {

    private final String name;
    private final String city;
    private final int imageResource;

    public Stadium(String name, String city, int imageResource) {
        this.name = name;
        this.city = city;
        this.imageResource = imageResource;
    }

    public String getName() { return name; }
    public String getCity() { return city; }
    public int getImageResource() { return imageResource; }
}