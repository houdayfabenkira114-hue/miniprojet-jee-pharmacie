package com.pharmacie.service;

import com.pharmacie.dao.CommandeDao;
import com.pharmacie.dao.CommandeDaoJdbc;
import com.pharmacie.model.Medicament;
import com.pharmacie.model.Utilisateur;
import java.time.LocalDate;
import java.util.List;

public class CommandeServiceImpl implements CommandeService {

    private final CommandeDao commandeDao = new CommandeDaoJdbc();

    @Override
    public Utilisateur login(String login, String password) throws Exception {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return null;
        }
        return commandeDao.authentifier(login.trim(), password);
    }

    @Override
    public List<Medicament> listerMedicaments() throws Exception {
        return commandeDao.findAllMedicaments();
    }

    @Override
    public void passerCommande(int utilisateurId, int medicamentId, int quantite) throws Exception {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être supérieure à 0.");
        }

        Medicament med = commandeDao.findMedicamentById(medicamentId);
        if (med == null) {
            throw new IllegalArgumentException("Médicament introuvable.");
        }

        if (med.getDatePeremption() != null && med.getDatePeremption().isBefore(LocalDate.now())) {
            throw new IllegalStateException("Commande refusée : médicament périmé (" + med.getDatePeremption() + ").");
        }

        if (quantite > med.getStock()) {
            throw new IllegalStateException("Commande refusée : stock insuffisant (disponible : " + med.getStock() + ").");
        }

        double total = med.getPrix() * quantite;
        commandeDao.enregistrerCommande(utilisateurId, medicamentId, quantite, total);
    }
    @Override
    public java.util.List<com.pharmacie.model.Commande> listerCommandes() {
        return commandeDao.listerToutes();
    }

    @Override
    public void supprimerCommande(int id) {
        commandeDao.supprimer(id);
    }

}
