<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Commandes - Pharmacie</title>
    <link href="https://jsdelivr.net" rel="stylesheet">
</head>
<body class="bg-light">

<!-- Barre de navigation -->
<nav class="navbar navbar-dark bg-success mb-4">
    <div class="container">
        <span class="navbar-brand mb-0 h1">Pharmacie - Espace Commandes</span>
        <div class="d-flex align-items-center text-white">
            <span class="me-3">Bienvenue, <strong>${sessionScope.utilisateur.nom}</strong></span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-light btn-sm">Déconnexion</a>
        </div>
    </div>
</nav>

<div class="container">
    <!-- Messages de succès ou d'erreur -->
    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">${erreur}</div>
    </c:if>
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>

    <div class="row">
        <!-- Formulaire d'ajout d'une commande -->
        <div class="col-md-4 mb-4">
            <div class="card shadow-sm">
                <div class="card-header bg-success text-white">
                    Nouvelle Commande
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/commande" method="post">
                        <input type="hidden" name="action" value="ajouter">

                        <div class="mb-3">
                            <label for="medicamentId" class="form-label">Médicament</label>
                            <select class="form-select" id="medicamentId" name="medicamentId" required>
                                <option value="">-- Choisir un médicament --</option>
                                <c:forEach var="med" items="${medicaments}">
                                    <option value="${med.id}">
                                        ${med.nom} (${med.prix} DH - Stock: ${med.stock})
                                    </option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="quantite" class="form-label">Quantité</label>
                            <input type="number" class="form-control" id="quantite" name="quantite" min="1" value="1" required>
                        </div>

                        <button type="submit" class="btn btn-success w-100">Enregistrer la commande</button>
                    </form>
                </div>
            </div>
        </div>

        <!-- Tableau des commandes enregistrées -->
        <div class="col-md-8">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white">
                    Historique des Commandes
                </div>
                <div class="card-body p-0">
                    <table class="table table-striped table-hover mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>#ID</th>
                                <th>ID Médicament</th>
                                <th>Quantité</th>
                                <th>Total (DH)</th>
                                <th>Date</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="cmd" items="${commandes}">
                                <tr>
                                    <td>${cmd.id}</td>
                                    <td>${cmd.medicamentId}</td>
                                    <td>${cmd.quantite}</td>
                                    <td><strong>${cmd.total} DH</strong></td>
                                    <td>${cmd.dateCommande}</td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/commande?action=supprimer&id=${cmd.id}" 
                                           class="btn btn-danger btn-sm"
                                           onclick="return confirm('Supprimer cette commande ?');">
                                           Supprimer
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty commandes}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted py-3">Aucune commande enregistrée.</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>
