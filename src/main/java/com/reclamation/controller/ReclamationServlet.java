package com.reclamation.controller;

import com.reclamation.entity.User;
import com.reclamation.entity.Reclamation;
import com.reclamation.service.ReclamationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/user/reclamations")
public class ReclamationServlet extends HttpServlet {

    private final ReclamationService reclamationService = new ReclamationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User utilisateur = (session == null) ? null : (User) session.getAttribute("user");

        if (utilisateur == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String action = request.getParameter("action");

        if (action == null || action.equals("list")) {

            List<Reclamation> reclamations =
                    reclamationService.listerParUtilisateur(utilisateur.getId());

            request.setAttribute("reclamations", reclamations);
            request.getRequestDispatcher("/user/dashboard.jsp")
                    .forward(request, response);

        } else if (action.equals("details")) {

            try {
                int id = Integer.parseInt(request.getParameter("id"));

                Reclamation reclamation = reclamationService.chercherParId(id);

                if (reclamation == null
                        || reclamation.getUser().getId() != utilisateur.getId()) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                request.setAttribute("reclamation", reclamation);
                request.setAttribute("commentaires",
                        reclamationService.listerCommentaires(id));
                request.setAttribute("historique",
                        reclamationService.listerHistorique(id));

                request.getRequestDispatcher("/user/details.jsp")
                        .forward(request, response);

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        User utilisateur = (session == null) ? null : (User) session.getAttribute("user");

        if (utilisateur == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String action = request.getParameter("action");

        try {

            if ("create".equals(action)) {

                String titre = request.getParameter("titre");
                String description = request.getParameter("description");

                reclamationService.creerReclamation(titre, description, utilisateur);

                response.sendRedirect(request.getContextPath()
                        + "/user/reclamations?action=list");

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                Reclamation reclamation = reclamationService.chercherParId(id);

                if (reclamation == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                reclamation.setTitre(request.getParameter("titre"));
                reclamation.setDescription(request.getParameter("description"));

                reclamationService.modifier(reclamation, utilisateur);

                response.sendRedirect(request.getContextPath()
                        + "/user/reclamations?action=list");

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                reclamationService.supprimer(id, utilisateur);

                response.sendRedirect(request.getContextPath()
                        + "/user/reclamations?action=list");

            } else if ("comment".equals(action)) {

                int id = Integer.parseInt(request.getParameter("reclamationId"));
                String contenu = request.getParameter("contenu");

                reclamationService.ajouterCommentaire(id, contenu, utilisateur);

                response.sendRedirect(request.getContextPath()
                        + "/user/reclamations?action=details&id=" + id);

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (IllegalArgumentException | SecurityException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}
