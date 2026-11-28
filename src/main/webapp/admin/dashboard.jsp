<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Espace administrateur</title>
</head>
<body>

    <h1>Administration - <c:out value="${sessionScope.user.prenom}"/></h1>
    <p>Espace admin : ici s'afficheront toutes les réclamations.</p>

    <a href="${pageContext.request.contextPath}/logout">Se déconnecter</a>

</body>
</html>