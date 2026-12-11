package com.pharmacie.dao;

import java.util.List;
import com.pharmacie.model.Commande;
import com.pharmacie.model.Medicament;
import com.pharmacie.model.Utilisateur;

public interface CommandeDao {
    void ajouter(Commande commande);
    List<Commande> listerToutes();
    Commande trouverParId(int id);
    void supprimer(int id);

    
    List<Medicament> findAllMedicaments();
    Medicament findMedicamentById(int id);
    Utilisateur authentifier(String login, String password);
    void enregistrerCommande(int utilisateurId, int medicamentId, int quantite, double total);
}
