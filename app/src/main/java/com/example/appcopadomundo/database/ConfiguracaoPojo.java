package com.example.appcopadomundo.database;

public class ConfiguracaoPojo {
    private int id;
    private String idioma;

    public ConfiguracaoPojo() {}

    public ConfiguracaoPojo(int id, String idioma) {
        this.id = id;
        this.idioma = idioma;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
}