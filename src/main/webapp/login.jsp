
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Connexion - Réclamations</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<div class="auth-container">

    <div class="auth-card">

        <div class="logo">Réclamations.</div>

        <h1>Bienvenue !</h1>

        <p class="subtitle">
            Connectez-vous pour accéder à votre espace personnel.
        </p>

        <!-- Message d'erreur -->
        <c:if test="${not empty erreur}">
            <div class="alert alert-error">
                <c:out value="${erreur}"/>
            </div>
        </c:if>

        <!-- Message après inscription -->
        <c:if test="${not empty message}">
            <div class="alert alert-success">
                <c:out value="${message}"/>
            </div>
        </c:if>

        <!-- Formulaire de connexion -->
        <form action="${pageContext.request.contextPath}/login"
              method="post">

            <div class="form-group">
                <label for="email">Adresse e-mail</label>

                <input class="form-control"
                       type="email"
                       id="email"
                       name="email"
                       placeholder="exemple@email.com"
                       required>
            </div>

            <div class="form-group">
                <label for="password">Mot de passe</label>

                <input class="form-control"
                       type="password"
                       id="password"
                       name="password"
                       placeholder="Votre mot de passe"
                       required>
            </div>

            <button type="submit" class="btn btn-primary btn-block">
                Se connecter
            </button>

        </form>

        <div class="auth-footer">
            Vous n'avez pas de compte ?

            <a href="${pageContext.request.contextPath}/register">
                Créer un compte
            </a>
        </div>

    </div>

</div>

</body>
</html>
