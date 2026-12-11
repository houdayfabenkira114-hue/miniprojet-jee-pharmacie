package com.pharmacie.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.pharmacie.model.Commande;
import com.pharmacie.util.DBConnection;

public class CommandeDaoJdbc implements CommandeDao {

    @Override
    public void ajouter(Commande commande) {
        String sql = "INSERT INTO commande (utilisateur_id, medicament_id, quantite, total) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, commande.getUtilisateurId());
            ps.setInt(2, commande.getMedicamentId());
            ps.setInt(3, commande.getQuantite());
            ps.setDouble(4, commande.getTotal());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de la commande", e);
        }
    }

    @Override
    public List<Commande> listerToutes() {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT * FROM commande ORDER BY date_commande DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                commandes.add(mapResultSetToCommande(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des commandes", e);
        }
        return commandes;
    }

    @Override
    public Commande trouverParId(int id) {
        String sql = "SELECT * FROM commande WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCommande(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche de la commande id=" + id, e);
        }
        return null;
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM commande WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de la commande", e);
        }
    }

    private Commande mapResultSetToCommande(ResultSet rs) throws SQLException {
        Commande c = new Commande();
        c.setId(rs.getInt("id"));
        c.setUtilisateurId(rs.getInt("utilisateur_id"));
        c.setMedicamentId(rs.getInt("medicament_id"));
        c.setQuantite(rs.getInt("quantite"));
        c.setTotal(rs.getDouble("total"));

        Timestamp ts = rs.getTimestamp("date_commande");
        if (ts != null) {
            c.setDateCommande(ts.toLocalDateTime());
        }
        return c;
    }
}
