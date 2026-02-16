package com.airline.dao;

import com.airline.model.Flight;
import com.airline.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FlightDAO {

    public List<Flight> search(String origin, String destination) {
        List<Flight> flights = new ArrayList<>();
        String sql =
            "SELECT * FROM flights " +
            "WHERE LOWER(origin) = LOWER(?) " +
            "AND LOWER(destination) = LOWER(?) " +
            "AND available_seats > 0";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, origin.trim());
            ps.setString(2, destination.trim());


            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Flight f = new Flight();
                f.setId(rs.getInt("id"));
                f.setFlightNumber(rs.getString("flight_number"));
                f.setOrigin(rs.getString("origin"));
                f.setDestination(rs.getString("destination"));
                f.setDepartureDate(rs.getTimestamp("departure_date").toLocalDateTime());
                f.setAvailableSeats(rs.getInt("available_seats"));
                f.setPrice(rs.getDouble("price"));
                flights.add(f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flights;
    }

    public List<String> getAvailableOrigins() {
        return getDistinctValues("origin");
    }

    public List<String> getAvailableDestinations() {
        return getDistinctValues("destination");
    }

    public Map<String, List<String>> getDestinationMapByOrigin() {
        Map<String, List<String>> destinationMap = new LinkedHashMap<>();
        String sql = "SELECT DISTINCT origin, destination FROM flights " +
                "WHERE origin IS NOT NULL AND destination IS NOT NULL " +
                "AND TRIM(origin) <> '' AND TRIM(destination) <> '' " +
                "ORDER BY origin, destination";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String origin = rs.getString("origin");
                String destination = rs.getString("destination");
                destinationMap.computeIfAbsent(origin, k -> new ArrayList<>()).add(destination);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return destinationMap;
    }

    private List<String> getDistinctValues(String columnName) {
        List<String> values = new ArrayList<>();
        String sql = "SELECT DISTINCT " + columnName + " FROM flights " +
                "WHERE " + columnName + " IS NOT NULL AND TRIM(" + columnName + ") <> '' " +
                "ORDER BY " + columnName;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                values.add(rs.getString(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return values;
    }
}
