package com.airline.controller;

import com.airline.dao.ReservationDAO;
import com.airline.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

import java.io.IOException;

@WebServlet("/reserve")
public class ReserveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String flightIdParam = req.getParameter("flightId");
        int flightId;
        try {
            flightId = Integer.parseInt(flightIdParam);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid flightId");
            return;
        }

        ReservationDAO dao = new ReservationDAO();
        double price = dao.getFlightPrice(flightId);
        if (price <= 0) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Flight not found");
            return;
        }

        boolean ok = dao.createReservation(user.getId(), flightId, price);

        if (ok) {
            resp.sendRedirect("confirmation.jsp");
        } else {
            req.setAttribute("error", "Reservation failed. No seats available.");
            req.getRequestDispatcher("search-flights.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
    }
}
