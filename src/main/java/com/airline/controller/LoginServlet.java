package com.airline.controller;

import com.airline.dao.UserDAO;
import com.airline.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user;
        try {
            user = new UserDAO().login(username, password);
        } catch (IllegalStateException e) {
            req.setAttribute("error", "Database unavailable. Please try again later.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            resp.sendRedirect("home.jsp");
        } else {
            req.setAttribute("error", "Username or password incorrect");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
