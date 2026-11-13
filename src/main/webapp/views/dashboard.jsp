
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.reclamation.entity.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect(
            request.getContextPath() + "/login.jsp"
        );
        return;
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Espace utilisateur</title>
</head>
<body>

    <h1>Bienvenue <%= user.getPrenom() %> !</h1>

    <p>Bienvenue dans votre espace personnel.</p>

    <a href="<%= request.getContextPath() %>/logout">
        Déconnexion
    </a>

</body>
</html>
