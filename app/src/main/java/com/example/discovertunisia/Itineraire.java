package com.example.discovertunisia;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Itineraire {
    private String id;
    private String nom;
    private List<String> sites;

    public Itineraire(String nom) {
        this.id = UUID.randomUUID().toString();
        this.nom = nom;
        this.sites = new ArrayList<>();
    }

    public Itineraire(String id, String nom, List<String> sites) {
        this.id = id;
        this.nom = nom;
        this.sites = (sites != null) ? sites : new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<String> getSites() {
        return sites;
    }

    public void setSites(List<String> sites) {
        this.sites = sites;
    }
}