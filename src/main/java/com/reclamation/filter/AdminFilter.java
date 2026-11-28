package com.reclamation.filter;

import com.reclamation.entity.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/admin/*")
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        User utilisateur = (session == null)
                ? null
                : (User) session.getAttribute("user");

        if (utilisateur == null || !"ADMIN".equals(utilisateur.getRole())) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Accès réservé à l'administrateur.");
            return;
        }

        chain.doFilter(request, response);
    }
}
