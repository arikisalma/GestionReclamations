
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Inscription | ReclaManager</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<div class="auth-container">

    <div class="auth-card">

        <div class="logo">ReclaManager.</div>

        <h1>Créer un compte</h1>

        <p class="subtitle">
            Inscrivez-vous pour déposer et suivre vos réclamations.
        </p>

        <c:if test="${not empty erreur}">
            <div class="alert alert-error">
                <c:out value="${erreur}"/>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <div class="form-group">

                <label for="nom">Nom</label>

                <input
                    type="text"
                    id="nom"
                    name="nom"
                    class="form-control"
                    placeholder="Votre nom"
                    value="<c:out value='${param.nom}'/>"
                    required>

            </div>

            <div class="form-group">

                <label for="prenom">Prénom</label>

                <input
                    type="text"
                    id="prenom"
                    name="prenom"
                    class="form-control"
                    placeholder="Votre prénom"
                    value="<c:out value='${param.prenom}'/>"
                    required>

            </div>

            <div class="form-group">

                <label for="email">Adresse e-mail</label>

                <input
                    type="email"
                    id="email"
                    name="email"
                    class="form-control"
                    placeholder="exemple@email.com"
                    value="<c:out value='${param.email}'/>"
                    required>

            </div>

            <div class="form-group">

                <label for="password">Mot de passe</label>

                <input
                    type="password"
                    id="password"
                    name="password"
                    class="form-control"
                    placeholder="Choisissez un mot de passe"
                    required>

            </div>

            <button type="submit" class="btn btn-primary btn-block">
                Créer mon compte
            </button>

        </form>

        <div class="auth-footer">

            Vous avez déjà un compte ?

            <a href="${pageContext.request.contextPath}/login">
                Se connecter
            </a>

        </div>

    </div>

</div>

</body>
</html>
