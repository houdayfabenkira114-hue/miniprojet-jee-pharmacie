package com.pharmacie.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pharmacie.model.fournisseur;
import com.pharmacie.util.DBConnection;

public class FournisseurDaoJdbc implements FournisseurDao {

    @Override
    public void ajouter(fournisseur f) {
        String sql = "INSERT INTO fournisseur (nom, telephone, adresse, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, f.getNom());
            ps.setString(2, f.getTelephone());
            ps.setString(3, f.getAdresse());
            ps.setString(4, f.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du fournisseur", e);
        }
    }

    @Override
    public List<fournisseur> listerTous() {
        List<fournisseur> liste = new ArrayList<>();
        String sql = "SELECT * FROM fournisseur ORDER BY nom ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(mapResultSetToFournisseur(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des fournisseurs", e);
        }
        return liste;
    }

    @Override
    public fournisseur trouverParId(int id) {
        String sql = "SELECT * FROM fournisseur WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFournisseur(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du fournisseur id=" + id, e);
        }
        return null;
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM fournisseur WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du fournisseur", e);
        }
    }

    private fournisseur mapResultSetToFournisseur(ResultSet rs) throws SQLException {
        fournisseur f = new fournisseur();
        f.setId(rs.getInt("id"));
        f.setNom(rs.getString("nom"));
        f.setTelephone(rs.getString("telephone"));
        f.setAdresse(rs.getString("adresse"));
        f.setEmail(rs.getString("email"));
        return f;
    }
}
