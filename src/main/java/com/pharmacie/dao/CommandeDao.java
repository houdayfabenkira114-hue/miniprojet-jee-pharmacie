package com.pharmacie.dao;

import java.util.List;
import com.pharmacie.model.Commande;

public interface CommandeDao {
    void ajouter(Commande commande);
    List<Commande> listerToutes();
    Commande trouverParId(int id);
    void supprimer(int id);
}
