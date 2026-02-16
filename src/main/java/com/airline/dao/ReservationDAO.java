package com.airline.dao;

import com.airline.model.ReservationView;
import com.airline.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    public boolean createReservation(int userId, int flightId, double price) {

        String insertReservation =
            "INSERT INTO reservations(user_id, flight_id, status, total_price) VALUES (?, ?, 'CONFIRMED', ?)";

        String updateSeats =
            "UPDATE flights SET available_seats = available_seats - 1 WHERE id = ? AND available_seats > 0";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps1 = conn.prepareStatement(updateSeats);
                 PreparedStatement ps2 = conn.prepareStatement(insertReservation)) {

                ps1.setInt(1, flightId);
                int updated = ps1.executeUpdate();
                if (updated == 0) {
                    conn.rollback();
                    return false;
                }

                ps2.setInt(1, userId);
                ps2.setInt(2, flightId);
                ps2.setDouble(3, price);
                ps2.executeUpdate();

                conn.commit();
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public double getFlightPrice(int flightId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT price FROM flights WHERE id=?")) {

            ps.setInt(1, flightId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("price");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<ReservationView> getAllReservations() {
        List<ReservationView> reservations = new ArrayList<>();
        String sql = "SELECT r.id AS reservation_id, u.username, u.full_name, " +
                "f.flight_number, f.origin, f.destination, f.departure_date, " +
                "r.total_price, r.status " +
                "FROM reservations r " +
                "JOIN users u ON r.user_id = u.id " +
                "JOIN flights f ON r.flight_id = f.id " +
                "ORDER BY f.departure_date DESC, r.id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReservationView view = new ReservationView();
                view.setReservationId(rs.getInt("reservation_id"));
                view.setUsername(rs.getString("username"));
                view.setFullName(rs.getString("full_name"));
                view.setFlightNumber(rs.getString("flight_number"));
                view.setOrigin(rs.getString("origin"));
                view.setDestination(rs.getString("destination"));
                view.setDepartureDate(String.valueOf(rs.getTimestamp("departure_date")));
                view.setTotalPrice(rs.getDouble("total_price"));
                view.setStatus(rs.getString("status"));
                reservations.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return reservations;
    }
}
