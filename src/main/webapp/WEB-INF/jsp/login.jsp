<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion - Pharmacie</title>
    <link href="https://jsdelivr.net" rel="stylesheet">
</head>
<body class="bg-light d-flex align-items-center justify-content-center" style="height: 100vh;">

<div class="card shadow-sm p-4" style="width: 100%; max-width: 400px;">
    <h3 class="text-center text-success mb-4">Gestion Pharmacie</h3>

    <!-- Affichage du message d'erreur envoyé par LoginServlet -->
    <c:if test="${not empty erreur}">
        <div class="alert alert-danger text-center" role="alert">
            ${erreur}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="mb-3">
            <label for="login" class="form-label">Identifiant (Login)</label>
            <input type="text" class="form-control" id="login" name="login" placeholder="Ex: admin" required>
        </div>

        <div class="mb-3">
            <label for="password" class="form-label">Mot de passe</label>
            <input type="password" class="form-control" id="password" name="password" placeholder="••••" required>
        </div>

        <button type="submit" class="btn btn-success w-100">Se connecter</button>
    </form>
</div>

</body>
</html>
