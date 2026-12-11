<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Commandes - Pharmacie</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 0;
            color: #333;
        }
        .navbar {
            background-color: #198754;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        .navbar-brand {
            font-size: 20px;
            font-weight: bold;
        }
        .navbar-links a {
            color: white;
            text-decoration: none;
            margin-left: 12px;
            border: 1px solid rgba(255,255,255,0.8);
            padding: 6px 14px;
            border-radius: 5px;
            font-size: 14px;
            transition: 0.2s;
        }
        .navbar-links a:hover {
            background-color: white;
            color: #198754;
        }
        .container {
            max-width: 1150px;
            margin: 30px auto;
            padding: 0 20px;
        }
        .alert {
            padding: 12px 16px;
            border-radius: 6px;
            margin-bottom: 20px;
            font-weight: 500;
        }
        .alert-success { background-color: #d1e7dd; color: #0f5132; border: 1px solid #badbcc; }
        .alert-danger { background-color: #f8d7da; color: #842029; border: 1px solid #f5c2c7; }
        .grid {
            display: flex;
            gap: 24px;
            align-items: flex-start;
        }
        .card {
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            overflow: hidden;
        }
        .card-form { flex: 1; }
        .card-table { flex: 2; }
        .card-header {
            background-color: #198754;
            color: white;
            padding: 14px 18px;
            font-weight: bold;
            font-size: 16px;
        }
        .card-header.dark {
            background-color: #212529;
        }
        .card-body {
            padding: 20px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 6px;
            font-weight: 600;
            font-size: 14px;
        }
        select, input {
            width: 100%;
            padding: 9px 12px;
            border: 1px solid #ced4da;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 14px;
            background-color: white;
        }
        select:focus, input:focus {
            border-color: #198754;
            outline: none;
        }
        .btn-submit {
            background-color: #198754;
            color: white;
            border: none;
            padding: 11px;
            width: 100%;
            border-radius: 5px;
            cursor: pointer;
            font-size: 15px;
            font-weight: bold;
            transition: 0.2s;
        }
        .btn-submit:hover {
            background-color: #157347;
        }
        .btn-danger {
            background-color: #dc3545;
            color: white;
            text-decoration: none;
            padding: 6px 12px;
            border-radius: 4px;
            font-size: 13px;
            display: inline-block;
        }
        .btn-danger:hover {
            background-color: #bb2d3b;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 12px 15px;
            text-align: left;
            border-bottom: 1px solid #e9ecef;
            font-size: 14px;
        }
        th {
            background-color: #f8f9fa;
            font-weight: 600;
            color: #495057;
        }
        tr:hover {
            background-color: #f8f9fa;
        }
        .empty-row {
            text-align: center;
            color: #6c757d;
            padding: 25px;
        }
    </style>
</head>
<body>

<div class="navbar">
    <span class="navbar-brand">Pharmacie - Espace Commandes</span>
    <div class="navbar-links">
        <span>Bienvenue, <strong>${sessionScope.utilisateur.nom}</strong></span>
        <a href="${pageContext.request.contextPath}/fournisseur">Fournisseurs</a>
        <a href="${pageContext.request.contextPath}/logout">Déconnexion</a>
    </div>
</div>

<div class="container">
    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">${erreur}</div>
    </c:if>
    <c:if test="${not empty message or param.ok == '1'}">
        <div class="alert alert-success">Opération effectuée avec succès.</div>
    </c:if>

    <div class="grid">
        <!-- Formulaire d'ajout d'une commande -->
        <div class="card card-form">
            <div class="card-header">Nouvelle Commande</div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/commande" method="post">
                    <input type="hidden" name="action" value="ajouter">

                    <div class="form-group">
                        <label for="medicamentId">Médicament</label>
                        <select id="medicamentId" name="medicamentId" required>
                            <option value="">-- Choisir un médicament --</option>
                            <c:forEach var="med" items="${medicaments}">
                                <option value="${med.id}">
                                    ${med.nom} (${med.prix} DH - Stock: ${med.stock})
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="quantite">Quantité</label>
                        <input type="number" id="quantite" name="quantite" min="1" value="1" required>
                    </div>

                    <button type="submit" class="btn-submit">Enregistrer la commande</button>
                </form>
            </div>
        </div>

        <!-- Tableau des commandes enregistrées -->
        <div class="card card-table">
            <div class="card-header dark">Historique des Commandes</div>
            <div class="card-body" style="padding: 0;">
                <table>
                    <thead>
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
                                       class="btn-danger"
                                       onclick="return confirm('Supprimer cette commande ?');">
                                       Supprimer
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty commandes}">
                            <tr>
                                <td colspan="6" class="empty-row">Aucune commande enregistrée.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

</body>
</html>
