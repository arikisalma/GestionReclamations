<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
</head>
<body>

    <h1>Connexion</h1>

    <c:if test="${param.success == '1'}">
        <p style="color:green;">Compte créé, vous pouvez vous connecter.</p>
    </c:if>
    <c:if test="${param.error == '1'}">
        <p style="color:red;">Email ou mot de passe incorrect.</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">

        <label>Email :</label>
        <input type="email" name="email" required>
        <br><br>

        <label>Mot de passe :</label>
        <input type="password" name="password" required>
        <br><br>

        <button type="submit">Se connecter</button>

    </form>

    <p>Vous n'avez pas de compte ?
        <a href="register.jsp">Créer un compte</a>
    </p>

</body>
</html>