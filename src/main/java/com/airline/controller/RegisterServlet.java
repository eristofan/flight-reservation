package com.airline.controller;

import com.airline.dao.UserDAO;
import com.airline.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User u = new User();
        u.setFullName(req.getParameter("fullName"));
        u.setEmail(req.getParameter("email"));
        u.setUsername(req.getParameter("username"));
        u.setPassword(req.getParameter("password"));

        boolean ok = new UserDAO().register(u);

        if (ok) {
            resp.sendRedirect("login.jsp");
        } else {
            resp.getWriter().println("Registration failed");
        }
    }
}
