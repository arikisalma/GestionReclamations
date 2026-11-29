
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Espace administrateur</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<nav class="navbar">
    <div class="container navbar-content">

        <div class="logo">Réclamations. | Admin</div>

        <div class="nav-links">
            <span>
                Bonjour,
                <c:out value="${sessionScope.user.prenom}"/>
            </span>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/logout">
                Déconnexion
            </a>
        </div>

    </div>
</nav>

<main class="container dashboard">

    <section class="welcome">
        <h1>Tableau de bord administrateur</h1>
        <p>Consultez et gérez les réclamations des utilisateurs.</p>
    </section>

    <section class="section-card">

        <h2 class="section-title">Toutes les réclamations</h2>

        <c:choose>

            <c:when test="${empty reclamations}">
                <p>Aucune réclamation enregistrée.</p>
            </c:when>

            <c:otherwise>

                <div class="table-wrapper">

                    <table class="data-table">

                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>Titre</th>
                            <th>Utilisateur</th>
                            <th>Date</th>
                            <th>Statut</th>
                            <th>Actions</th>
                        </tr>
                        </thead>

                        <tbody>

                        <c:forEach var="r" items="${reclamations}">

                            <tr>
                                <td><c:out value="${r.id}"/></td>

                                <td><c:out value="${r.titre}"/></td>

                                <td>
                                    <c:out value="${r.user.prenom}"/>
                                    <c:out value="${r.user.nom}"/>
                                </td>

                                <td>
                                    <c:out value="${r.dateCreation}"/>
                                </td>

                                <td>
                                    <c:choose>
                                        <c:when test="${r.statut == 'EN_ATTENTE'}">
                                            <span class="status status-attente">
                                                En attente
                                            </span>
                                        </c:when>

                                        <c:when test="${r.statut == 'EN_COURS'}">
                                            <span class="status status-cours">
                                                En cours
                                            </span>
                                        </c:when>

                                        <c:when test="${r.statut == 'RESOLUE'}">
                                            <span class="status status-resolue">
                                                Résolue
                                            </span>
                                        </c:when>

                                        <c:when test="${r.statut == 'REJETEE'}">
                                            <span class="status status-rejetee">
                                                Rejetée
                                            </span>
                                        </c:when>

                                        <c:otherwise>
                                            <c:out value="${r.statut}"/>
                                        </c:otherwise>
                                    </c:choose>
                                </td>

                                <td>
                                    <a class="btn btn-secondary"
                                       href="${pageContext.request.contextPath}/admin/reclamations?action=details&id=${r.id}">
                                        Détails
                                    </a>

                                    <form action="${pageContext.request.contextPath}/admin/reclamations"
                                          method="post"
                                          style="margin-top:8px;">

                                        <input type="hidden"
                                               name="action"
                                               value="status">

                                        <input type="hidden"
                                               name="id"
                                               value="${r.id}">

                                        <select class="form-control"
                                                name="statut"
                                                required>

                                            <option value="EN_ATTENTE"
                                                ${r.statut == 'EN_ATTENTE' ? 'selected' : ''}>
                                                En attente
                                            </option>

                                            <option value="EN_COURS"
                                                ${r.statut == 'EN_COURS' ? 'selected' : ''}>
                                                En cours
                                            </option>

                                            <option value="RESOLUE"
                                                ${r.statut == 'RESOLUE' ? 'selected' : ''}>
                                                Résolue
                                            </option>

                                            <option value="REJETEE"
                                                ${r.statut == 'REJETEE' ? 'selected' : ''}>
                                                Rejetée
                                            </option>

                                        </select>

                                        <button type="submit"
                                                class="btn btn-primary"
                                                style="margin-top:8px;">
                                            Changer le statut
                                        </button>

                                    </form>
                                </td>

                            </tr>

                        </c:forEach>

                        </tbody>

                    </table>

                </div>

            </c:otherwise>

        </c:choose>

    </section>

</main>

</body>
</html>
