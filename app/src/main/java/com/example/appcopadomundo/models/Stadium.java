package com.example.appcopadomundo.models;

public class Stadium {
    private String name;
    private String city;
    private int imageResource; // Referência da imagem no drawable

    public Stadium(String name, String city, int imageResource) {
        this.name = name;
        this.city = city;
        this.imageResource = imageResource;
    }

    public String getName() { return name; }
    public String getCity() { return city; }
    public int getImageResource() { return imageResource; }
}
