
package com.reclamation.controller;

import com.reclamation.entity.User;
import com.reclamation.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Vérification des champs
        if (nom == null || nom.trim().isEmpty()
                || prenom == null || prenom.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("erreur",
                    "Veuillez remplir tous les champs.");

            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);
            return;
        }

        try {
            // Création de l'utilisateur
            User utilisateur = new User();

            utilisateur.setNom(nom.trim());
            utilisateur.setPrenom(prenom.trim());
            utilisateur.setEmail(email.trim());

            // Le champ de l'entité s'appelle passwordHash
            // UserService va hacher le mot de passe avant l'enregistrement
            utilisateur.setPasswordHash(password);

            // Inscription
            userService.register(utilisateur);

            // Message de succès
            request.setAttribute("message",
                    "Inscription réussie ! Vous pouvez vous connecter.");

            request.getRequestDispatcher("/login.jsp")
                    .forward(request, response);

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());

            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            log("Erreur lors de l'inscription", e);

            request.setAttribute("erreur",
                    "Une erreur est survenue lors de l'inscription.");

            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);
        }
    }
}
