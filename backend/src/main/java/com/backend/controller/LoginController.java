package com.backend.controller;

import com.backend.dto.UserClient;
import com.backend.entity.User;
import com.backend.service.AuthService;
import com.backend.util.di.CustomDiContainer;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.hc.core5.http.HttpStatus;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    AuthService authService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        CustomDiContainer container = (CustomDiContainer) config.getServletContext().getAttribute("container");
         authService = container.getInstance(AuthService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getAttribute("email") == null || req.getAttribute("password") == null) {
            throw new ServletException("Invalidate email or password");
        }
        String email = req.getAttribute("email").toString();
        String password = req.getAttribute("password").toString();

        UserClient userClient = authService.login(email, password);

        HttpSession httpSession = req.getSession();
        httpSession.setAttribute("user", userClient);

        resp.sendRedirect(getServletContext().getContextPath() + "/home");

    }
}
