package com.pharmacie.model;

import java.time.LocalDateTime;

public class Commande {
    private int id;
    private int utilisateurId;
    private int medicamentId;
    private int quantite;
    private double total;
    private LocalDateTime dateCommande;

    public Commande() {
    }

    public Commande(int id, int utilisateurId, int medicamentId, int quantite, double total, LocalDateTime dateCommande) {
        this.id = id;
        this.utilisateurId = utilisateurId;
        this.medicamentId = medicamentId;
        this.quantite = quantite;
        this.total = total;
        this.dateCommande = dateCommande;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public int getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(int medicamentId) {
        this.medicamentId = medicamentId;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }
}
