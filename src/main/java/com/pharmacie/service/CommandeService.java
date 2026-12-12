package com.pharmacie.service;

import com.pharmacie.model.Medicament;
import com.pharmacie.model.Utilisateur;
import java.util.List;

public interface CommandeService {
    Utilisateur login(String login, String password) throws Exception;
    List<Medicament> listerMedicaments() throws Exception;
    void passerCommande(int utilisateurId, int medicamentId, int quantite) throws Exception;
    java.util.List<com.pharmacie.model.Commande> listerCommandes();
    void supprimerCommande(int id);

}
