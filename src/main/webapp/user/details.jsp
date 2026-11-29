
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Détails de la réclamation</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<nav class="navbar">
    <div class="container navbar-content">
        <div class="logo">Réclamations.</div>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/user/reclamations">
                Retour à mon espace
            </a>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/logout">
                Déconnexion
            </a>
        </div>
    </div>
</nav>

<main class="container dashboard">

    <section class="section-card">

        <h1 class="section-title">Détails de la réclamation</h1>

        <p><strong>Titre :</strong>
            <c:out value="${reclamation.titre}"/>
        </p>

        <p><strong>Description :</strong>
            <c:out value="${reclamation.description}"/>
        </p>

        <p><strong>Statut :</strong>
            <c:out value="${reclamation.statut}"/>
        </p>

        <p><strong>Date de création :</strong>
            <c:out value="${reclamation.dateCreation}"/>
        </p>

    </section>

    <!-- Modification autorisée dans l'interface si EN_ATTENTE -->
    <c:if test="${reclamation.statut == 'EN_ATTENTE'}">

        <section class="section-card">

            <h2 class="section-title">Modifier ma réclamation</h2>

            <form action="${pageContext.request.contextPath}/user/reclamations"
                  method="post">

                <input type="hidden" name="action" value="update">

                <input type="hidden"
                       name="id"
                       value="${reclamation.id}">

                <div class="form-group">
                    <label for="titre">Titre</label>

                    <input class="form-control"
                           type="text"
                           id="titre"
                           name="titre"
                           value="<c:out value='${reclamation.titre}'/>"
                           maxlength="150"
                           required>
                </div>

                <div class="form-group">
                    <label for="description">Description</label>

                    <textarea class="form-control"
                              id="description"
                              name="description"
                              rows="5"
                              required><c:out value="${reclamation.description}"/></textarea>
                </div>

                <button type="submit" class="btn btn-primary">
                    Enregistrer les modifications
                </button>

            </form>

        </section>

    </c:if>

    <!-- Commentaires -->
    <section class="section-card">

        <h2 class="section-title">Commentaires</h2>

        <c:choose>
            <c:when test="${empty commentaires}">
                <p>Aucun commentaire pour le moment.</p>
            </c:when>

            <c:otherwise>
                <c:forEach var="commentaire" items="${commentaires}">
                    <article class="reclamation-card">
                        <p>
                            <c:out value="${commentaire.contenu}"/>
                        </p>

                        <small>
                            Par
                            <c:out value="${commentaire.user.prenom}"/>
                            <c:out value="${commentaire.user.nom}"/>
                            — <c:out value="${commentaire.dateCreation}"/>
                        </small>
                    </article>
                </c:forEach>
            </c:otherwise>
        </c:choose>

        <form action="${pageContext.request.contextPath}/user/reclamations"
              method="post">

            <input type="hidden" name="action" value="comment">

            <input type="hidden"
                   name="reclamationId"
                   value="${reclamation.id}">

            <div class="form-group">
                <label for="contenu">Ajouter un commentaire</label>

                <textarea class="form-control"
                          id="contenu"
                          name="contenu"
                          rows="3"
                          required></textarea>
            </div>

            <button type="submit" class="btn btn-primary">
                Envoyer le commentaire
            </button>

        </form>

    </section>

    <!-- Historique des statuts -->
    <section class="section-card">

        <h2 class="section-title">Historique des statuts</h2>

        <c:choose>
            <c:when test="${empty historique}">
                <p>Aucun changement de statut enregistré.</p>
            </c:when>

            <c:otherwise>
                <c:forEach var="h" items="${historique}">
                    <article class="reclamation-card">
                        <p>
                            Ancien statut :
                            <c:out value="${h.ancienStatut}"/>
                        </p>

                        <p>
                            Nouveau statut :
                            <strong>
                                <c:out value="${h.nouveauStatut}"/>
                            </strong>
                        </p>

                        <small>
                            <c:out value="${h.dateModification}"/>
                        </small>
                    </article>
                </c:forEach>
            </c:otherwise>
        </c:choose>

    </section>

</main>

</body>
</html>
