
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mon espace - Réclamations</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<!-- Barre de navigation -->
<nav class="navbar">
    <div class="container navbar-content">

        <div class="logo">Réclamations.</div>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/user/reclamations">
                Mon espace
            </a>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/logout">
                Se déconnecter
            </a>
        </div>

    </div>
</nav>


<main class="container dashboard">

    <!-- Bienvenue -->
    <section class="welcome">
        <h1>
            Bonjour
            <c:out value="${sessionScope.user.prenom}"/> !
        </h1>

        <p>
            Bienvenue dans votre espace personnel.
            Vous pouvez déposer et suivre vos réclamations.
        </p>
    </section>


    <!-- Formulaire nouvelle réclamation -->
    <section class="section-card">

        <h2 class="section-title">Déposer une réclamation</h2>

        <form action="${pageContext.request.contextPath}/user/reclamations"
              method="post">

            <input type="hidden" name="action" value="create">

            <div class="form-group">
                <label for="titre">Titre de la réclamation</label>

                <input class="form-control"
                       type="text"
                       id="titre"
                       name="titre"
                       placeholder="Exemple : Problème de service"
                       maxlength="150"
                       required>
            </div>

            <div class="form-group">
                <label for="description">Description</label>

                <textarea class="form-control"
                          id="description"
                          name="description"
                          rows="5"
                          placeholder="Décrivez votre problème..."
                          required></textarea>
            </div>

            <button type="submit" class="btn btn-primary">
                Envoyer ma réclamation
            </button>

        </form>

    </section>


    <!-- Liste des réclamations -->
    <section class="section-card">

        <h2 class="section-title">Mes réclamations</h2>

        <c:choose>

            <c:when test="${empty reclamations}">
                <p>
                    Vous n'avez pas encore déposé de réclamation.
                </p>
            </c:when>

            <c:otherwise>

                <c:forEach var="r" items="${reclamations}">

                    <article class="reclamation-card">

                        <h3>
                            <c:out value="${r.titre}"/>
                        </h3>

                        <p>
                            <c:out value="${r.description}"/>
                        </p>

                        <p>
                            <strong>Statut :</strong>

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
                        </p>

                        <p>
                            <strong>Date :</strong>
                            <fmt:formatDate
                                value="${r.dateCreation}"
                                pattern="dd/MM/yyyy 'à' HH:mm"/>
                        </p>

                        <div class="reclamation-actions">

                            <a class="btn btn-secondary"
                               href="${pageContext.request.contextPath}/user/reclamations?action=details&id=${r.id}">
                                Voir les détails
                            </a>

                            <c:if test="${r.statut == 'EN_ATTENTE'}">

                                <a class="btn btn-primary"
                                   href="${pageContext.request.contextPath}/user/reclamations?action=details&id=${r.id}">
                                    Modifier
                                </a>

                                <form action="${pageContext.request.contextPath}/user/reclamations"
                                      method="post"
                                      onsubmit="return confirm('Voulez-vous vraiment supprimer cette réclamation ?');">

                                    <input type="hidden"
                                           name="action"
                                           value="delete">

                                    <input type="hidden"
                                           name="id"
                                           value="${r.id}">

                                    <button type="submit" class="btn btn-danger">
                                        Supprimer
                                    </button>

                                </form>

                            </c:if>

                        </div>

                    </article>

                </c:forEach>

            </c:otherwise>

        </c:choose>

    </section>

</main>

</body>
</html>
