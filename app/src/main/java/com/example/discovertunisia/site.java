package com.example.discovertunisia;

public class site {
    private int id;
    private String nom;
    private String description;
    private String gouvernorat;
    private String categorie;
    private double latitude;
    private double longitude;

    public site(int id, String nom, String description, String gouvernorat,
                String categorie, double latitude, double longitude) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.gouvernorat = gouvernorat;
        this.categorie = categorie;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public String getGouvernorat() { return gouvernorat; }
    public String getCategorie() { return categorie; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
}
