package com.reclamation.controller;

import com.reclamation.entity.User;
import com.reclamation.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User utilisateur = userService.login(email, password);

        if (utilisateur == null) {
            request.setAttribute("erreur", "Email ou mot de passe incorrect.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        HttpSession ancienneSession = request.getSession(false);

        if (ancienneSession != null) {
            ancienneSession.invalidate();
        }

        HttpSession session = request.getSession(true);
        session.setAttribute("user", utilisateur);

        if ("ADMIN".equals(utilisateur.getRole())) {
            response.sendRedirect(request.getContextPath() + "/admin/reclamations");
        } else {
            response.sendRedirect(request.getContextPath() + "/user/reclamations");
        }
    }
}
