package com.pharmacie.dao;

import java.util.List;
import com.pharmacie.model.fournisseur;

public interface FournisseurDao {
    void ajouter(fournisseur f);
    List<fournisseur> listerTous();
    fournisseur trouverParId(int id);
    void supprimer(int id);
}
