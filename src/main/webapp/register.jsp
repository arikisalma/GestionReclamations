<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Inscription</title>
</head>
<body>

    <h1>Créer un compte</h1>

    <c:if test="${param.error == '1'}">
        <p style="color:red;">Inscription impossible : champs invalides ou email déjà utilisé.</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="post">

        <label>Nom :</label>
        <input type="text" name="nom" required>
        <br><br>

        <label>Prénom :</label>
        <input type="text" name="prenom" required>
        <br><br>

        <label>Email :</label>
        <input type="email" name="email" required>
        <br><br>

        <label>Mot de passe :</label>
        <input type="password" name="password" required>
        <br><br>

        <button type="submit">S'inscrire</button>

    </form>

    <p>Vous avez déjà un compte ?
        <a href="login.jsp">Se connecter</a>
    </p>

</body>
</html>