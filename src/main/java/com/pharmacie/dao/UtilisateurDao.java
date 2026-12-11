package com.pharmacie.dao;

import com.pharmacie.model.Utilisateur;

public interface UtilisateurDao {
    Utilisateur authentifier(String username, String password);
    Utilisateur trouverParId(int id);
}

