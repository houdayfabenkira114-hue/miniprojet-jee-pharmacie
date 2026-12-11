package com.pharmacie.model;

import java.time.LocalDate;

public class Medicament {
    private int id;
    private String nom;
    private double prix;
    private int stock;
    private LocalDate datePeremption;
    private String fournisseurNom;

    public Medicament() {
    }

    public Medicament(int id, String nom, double prix, int stock, LocalDate datePeremption, String fournisseurNom) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.stock = stock;
        this.datePeremption = datePeremption;
        this.fournisseurNom = fournisseurNom;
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

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public LocalDate getDatePeremption() {
        return datePeremption;
    }

    public void setDatePeremption(LocalDate datePeremption) {
        this.datePeremption = datePeremption;
    }

    public String getFournisseurNom() {
        return fournisseurNom;
    }

    public void setFournisseurNom(String fournisseurNom) {
        this.fournisseurNom = fournisseurNom;
    }
}

