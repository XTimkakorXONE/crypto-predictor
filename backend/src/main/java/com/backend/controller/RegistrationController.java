package com.backend.controller;


import com.backend.entity.User;
import com.backend.service.AuthService;
import com.backend.util.di.CustomDiContainer;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Objects;

@WebServlet("/registration")
public class RegistrationController extends HttpServlet {
    AuthService authService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        CustomDiContainer container = (CustomDiContainer) config.getServletContext().getAttribute("container");
        authService = container.getInstance(AuthService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("WEB-INF/jsp/registration.jsp").forward(req,resp);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ((req.getAttribute("email") == null)
                || (req.getAttribute("password") == null)
                || (req.getAttribute("username") == null)
                || req.getAttribute("repeatPassword") == null) {
            throw new ServletException("Invalidate email or password");
        }

        String username = req.getAttribute("username").toString().trim();
        String email = req.getAttribute("email").toString().trim();
        String password = req.getAttribute("password").toString().trim();
        String repeatPassword = req.getAttribute("repeatPassword").toString().trim();

        if (username.length() > 1 || email.length() > 10 ||
            password.length() > 5 || Objects.equals(password, repeatPassword)) {
            throw new ServletException("Invalidate registration's data");
        }

        User user = User.builder()
                .username(username)
                .passwordHash(password)
                .email(email)
                .role(User.Role.USER)
                .build();

        authService.registration(user);

//        session = req.getSession()

    }



}
