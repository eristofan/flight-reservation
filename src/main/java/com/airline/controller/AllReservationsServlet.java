package com.airline.controller;

import com.airline.dao.ReservationDAO;
import com.airline.model.ReservationView;
import com.airline.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/all-reservations")
public class AllReservationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<ReservationView> reservations = new ReservationDAO().getAllReservations();
        req.setAttribute("reservations", reservations);
        req.getRequestDispatcher("all-reservations.jsp").forward(req, resp);
    }

}
