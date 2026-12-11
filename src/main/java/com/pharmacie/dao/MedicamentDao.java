package com.pharmacie.dao;

import java.util.List;
import com.pharmacie.model.Medicament;

public interface MedicamentDao {
    void ajouter(Medicament medicament);
    List<Medicament> listerTous();
    Medicament trouverParId(int id);
    void mettreAJourStock(int id, int nouvelleQuantite);
    void supprimer(int id);
}
