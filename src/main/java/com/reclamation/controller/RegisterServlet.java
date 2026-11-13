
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
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        User user = new User();

        user.setNom(request.getParameter("nom"));
        user.setPrenom(request.getParameter("prenom"));
        user.setEmail(request.getParameter("email"));
        user.setPassword(request.getParameter("password"));

        boolean success = userService.inscrire(user);

        if (success) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp?success=1"
            );
        } else {
            response.sendRedirect(
                    request.getContextPath() + "/register.jsp?error=1"
            );
        }
    }
}
