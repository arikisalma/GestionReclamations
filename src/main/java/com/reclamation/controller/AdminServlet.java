package com.reclamation.controller;

import com.reclamation.entity.Reclamation;
import com.reclamation.service.ReclamationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/reclamations")
public class AdminServlet extends HttpServlet {

    private final ReclamationService reclamationService = new ReclamationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null || action.equals("list")) {

            List<Reclamation> reclamations = reclamationService.listerToutes();

            request.setAttribute("reclamations", reclamations);

            request.getRequestDispatcher("/admin/dashboard.jsp")
                    .forward(request, response);

        } else if (action.equals("details")) {

            try {
                int id = Integer.parseInt(request.getParameter("id"));

                Reclamation reclamation = reclamationService.chercherParId(id);

                if (reclamation == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                request.setAttribute("reclamation", reclamation);
                request.setAttribute("commentaires",
                        reclamationService.listerCommentaires(id));
                request.setAttribute("historique",
                        reclamationService.listerHistorique(id));

                request.getRequestDispatcher("/admin/details.jsp")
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

        String action = request.getParameter("action");

        try {

            if ("status".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));
                String statut = request.getParameter("statut");

                reclamationService.changerStatut(id, statut);

                response.sendRedirect(request.getContextPath()
                        + "/admin/reclamations?action=list");

            } else if ("comment".equals(action)) {

                int id = Integer.parseInt(request.getParameter("reclamationId"));
                String contenu = request.getParameter("contenu");

                // L'utilisateur connecté est récupéré par le service
                // dans la version complète ci-dessous : il faut le récupérer
                // depuis la session avant d'appeler ajouterCommentaire.
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Action commentaire à compléter avec l'utilisateur connecté.");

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
