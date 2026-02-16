package com.airline.controller;

import com.airline.dao.FlightDAO;
import com.airline.model.Flight;
import com.airline.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/search-flights")
public class SearchFlightServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String origin = req.getParameter("origin");
        String destination = req.getParameter("destination");
        FlightDAO flightDAO = new FlightDAO();

        req.setAttribute("originOptions", flightDAO.getAvailableOrigins());
        req.setAttribute("destinationOptions", flightDAO.getAvailableDestinations());
        req.setAttribute("destinationMap", flightDAO.getDestinationMapByOrigin());

        if (origin != null && destination != null &&
            !origin.isBlank() && !destination.isBlank()) {

            List<Flight> flights = flightDAO.search(origin, destination);
            req.setAttribute("flights", flights);
        }

        req.getRequestDispatcher("search-flights.jsp")
           .forward(req, resp);
    }
}
