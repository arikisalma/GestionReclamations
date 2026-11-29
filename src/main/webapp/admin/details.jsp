
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Détails - Administration</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<nav class="navbar">
    <div class="container navbar-content">
        <div class="logo">Réclamations. | Admin</div>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/admin/reclamations">
                Retour au tableau de bord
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

        <p><strong>Numéro :</strong>
            <c:out value="${reclamation.id}"/>
        </p>

        <p><strong>Titre :</strong>
            <c:out value="${reclamation.titre}"/>
        </p>

        <p><strong>Description :</strong>
            <c:out value="${reclamation.description}"/>
        </p>

        <p><strong>Utilisateur :</strong>
            <c:out value="${reclamation.user.prenom}"/>
            <c:out value="${reclamation.user.nom}"/>
        </p>

        <p><strong>E-mail :</strong>
            <c:out value="${reclamation.user.email}"/>
        </p>

        <p><strong>Date :</strong>
            <c:out value="${reclamation.dateCreation}"/>
        </p>

        <p><strong>Statut actuel :</strong>
            <c:out value="${reclamation.statut}"/>
        </p>

    </section>

    <!-- Changement du statut -->
    <section class="section-card">

        <h2 class="section-title">Traiter la réclamation</h2>

        <form action="${pageContext.request.contextPath}/admin/reclamations"
              method="post">

            <input type="hidden" name="action" value="status">

            <input type="hidden"
                   name="id"
                   value="${reclamation.id}">

            <div class="form-group">
                <label for="statut">Nouveau statut</label>

                <select class="form-control" id="statut" name="statut" required>

                    <option value="EN_ATTENTE">En attente</option>
                    <option value="EN_COURS">En cours</option>
                    <option value="RESOLUE">Résolue</option>
                    <option value="REJETEE">Rejetée</option>

                </select>
            </div>

            <button type="submit" class="btn btn-primary">
                Enregistrer le statut
            </button>

        </form>

    </section>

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

    </section>

    <!-- Historique -->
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
