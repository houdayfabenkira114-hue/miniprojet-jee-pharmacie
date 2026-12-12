package com.pharmacie.web;

import com.pharmacie.model.Utilisateur;
import com.pharmacie.service.CommandeService;
import com.pharmacie.service.CommandeServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/commande")
public class CommandeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final CommandeService commandeService = new CommandeServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String action = request.getParameter("action");
            if ("supprimer".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr != null && !idStr.isEmpty()) {
                    commandeService.supprimerCommande(Integer.parseInt(idStr));
                }
                response.sendRedirect(request.getContextPath() + "/commande?ok=1");
                return;
            }

            request.setAttribute("medicaments", commandeService.listerMedicaments());
            request.setAttribute("commandes", commandeService.listerCommandes());
            request.getRequestDispatcher("/WEB-INF/jsp/commande.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Erreur chargement commande", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Utilisateur user = (Utilisateur) request.getSession().getAttribute("user");
            int medicamentId = Integer.parseInt(request.getParameter("medicamentId"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));

            commandeService.passerCommande(user.getId(), medicamentId, quantite);
            response.sendRedirect(request.getContextPath() + "/commande?ok=1");

        } catch (NumberFormatException e) {
            request.setAttribute("erreur", "Quantité invalide.");
            doGet(request, response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            request.setAttribute("erreur", e.getMessage());
            doGet(request, response);
        } catch (Exception e) {
            throw new ServletException("Erreur validation commande", e);
        }
    }
}
