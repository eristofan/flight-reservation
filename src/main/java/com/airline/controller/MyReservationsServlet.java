package com.airline.controller;

import com.airline.utils.DBConnection;
import com.airline.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/my-reservations")
public class MyReservationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<Map<String, Object>> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT r.id, f.flight_number, r.total_price, r.status " +
                 "FROM reservations r JOIN flights f ON r.flight_id=f.id " +
                 "WHERE r.user_id=?")) {

            ps.setInt(1, user.getId());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("flight", rs.getString("flight_number"));
                row.put("price", rs.getDouble("total_price"));
                row.put("status", rs.getString("status"));
                list.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        req.setAttribute("reservations", list);
        req.getRequestDispatcher("my-reservations.jsp").forward(req, resp);
    }
}
