package com.sau.cr.db;

import com.sau.cr.dto.Reservation;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class ReservationCrudOperations {

    // Veritabanı bilgileri
    static final String DB_URL = "jdbc:postgresql://localhost:5432/ccm26";
    static final String USER = "postgres";
    static final String PASS = "17halit17";

    // 1. GET (Fetch) İŞLEMİ
    public Optional<Reservation> getReservationById(int id) {
        Reservation reservation = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM Reservations WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                reservation = new Reservation();
                reservation.setId(resultSet.getInt("id"));
                reservation.setStudentId(resultSet.getInt("student_id"));
                reservation.setComputerId(resultSet.getInt("computer_id"));
                reservation.setDate(resultSet.getString("date"));
                reservation.setDuration(resultSet.getInt("duration"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }

        if (reservation != null)
            return Optional.of(reservation);
        else
            return Optional.empty();
    }

    // 2. SAVE (INSERT) İŞLEMİ
    public void saveReservation(Reservation reservation) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "INSERT INTO Reservations (id, student_id, computer_id, date, duration) VALUES (" +
                    reservation.getId() + ", " +
                    reservation.getStudentId() + ", " +
                    reservation.getComputerId() + ", '" +
                    reservation.getDate() + "', " +
                    reservation.getDuration() + ")";
            statement.executeUpdate(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // 3. UPDATE İŞLEMİ
    public void updateReservation(Reservation reservation) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "UPDATE Reservations SET " +
                    "student_id = " + reservation.getStudentId() + ", " +
                    "computer_id = " + reservation.getComputerId() + ", " +
                    "date = '" + reservation.getDate() + "', " +
                    "duration = " + reservation.getDuration() + " " +
                    "WHERE id = " + reservation.getId();
            statement.executeUpdate(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // 4. DELETE İŞLEMİ
    public void deleteReservation(int id) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM Reservations WHERE id = " + id;
            statement.executeUpdate(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
}