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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	private final CommandeService commandeService = new CommandeServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur user;
        try {
            user = commandeService.login(request.getParameter("login"), request.getParameter("password"));
        } catch (Exception e) {
            throw new ServletException("Erreur connexion", e);
        }

        if (user != null) {
            request.getSession(true).setAttribute("user", user);
            response.sendRedirect(request.getContextPath() + "/commande");
        } else {
            request.setAttribute("erreur", "Identifiant ou mot de passe incorrect.");
            request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
        }
    }
}
