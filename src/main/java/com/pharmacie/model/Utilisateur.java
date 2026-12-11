package com.pharmacie.model;

public class Utilisateur {
    private int id;
    private String nom;
    private String login;
    private String role;

    public Utilisateur() {
    }

    public Utilisateur(int id, String nom, String login, String role) {
        this.id = id;
        this.nom = nom;
        this.login = login;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

