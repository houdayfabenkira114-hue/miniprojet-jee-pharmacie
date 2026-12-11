package com.pharmacie.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pharmacie.model.Medicament;
import com.pharmacie.util.DBConnection;

public class MedicamentDaoJdbc implements MedicamentDao {

    @Override
    public void ajouter(Medicament medicament) {
        String sql = "INSERT INTO medicament (nom, prix, quantite_stock, date_peremption, fournisseur_nom) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, medicament.getNom());
            ps.setDouble(2, medicament.getPrix());
            ps.setInt(3, medicament.getStock());
            ps.setDate(4, medicament.getDatePeremption() != null ? Date.valueOf(medicament.getDatePeremption()) : null);
            ps.setString(5, medicament.getFournisseurNom());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du médicament", e);
        }
    }

    @Override
    public List<Medicament> listerTous() {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament ORDER BY nom ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                medicaments.add(mapResultSetToMedicament(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des médicaments", e);
        }
        return medicaments;
    }

    @Override
    public Medicament trouverParId(int id) {
        String sql = "SELECT * FROM medicament WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMedicament(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du médicament", e);
        }
        return null;
    }

    @Override
    public void mettreAJourStock(int id, int nouvelleQuantite) {
        String sql = "UPDATE medicament SET quantite_stock = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nouvelleQuantite);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour du stock", e);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM medicament WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du médicament", e);
        }
    }

    private Medicament mapResultSetToMedicament(ResultSet rs) throws SQLException {
        Medicament m = new Medicament();
        m.setId(rs.getInt("id"));
        m.setNom(rs.getString("nom"));
        m.setPrix(rs.getDouble("prix"));
        m.setStock(rs.getInt("quantite_stock"));

        Date datePeremp = rs.getDate("date_peremption");
        if (datePeremp != null) {
            m.setDatePeremption(datePeremp.toLocalDate());
        }

        m.setFournisseurNom(rs.getString("fournisseur_nom"));
        return m;
    }
}
