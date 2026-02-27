package com.sau.cr.db;

import com.sau.cr.dto.Computer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class ComputerCrudOperations {
    //veritabanı bağlantı bilgileri
    static final String DB_URL = "jdbc:postgresql://localhost:5432/ccm26";
    static final String USER = "postgres";
    static final String PASS = "17halit17";

    // 1. GET (Fetch) İŞLEMİ
    public Optional<Computer> getComputerById(int id) {
        Computer computer = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM Computers WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                computer = new Computer();
                computer.setId(resultSet.getInt("id"));
                computer.setBrand(resultSet.getString("brand"));
                computer.setModel(resultSet.getString("model"));
                computer.setSerialNumber(resultSet.getString("serial_number"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }

        if (computer != null)
            return Optional.of(computer);
        else
            return Optional.empty();
    }

    // 2. SAVE (INSERT) İŞLEMİ
    public void saveComputer(Computer computer) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "INSERT INTO Computers (id, brand, model, serial_number) VALUES (" +
                    computer.getId() + ", '" +
                    computer.getBrand() + "', '" +
                    computer.getModel() + "', '" +
                    computer.getSerialNumber() + "')";
            statement.executeUpdate(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // 3. UPDATE İŞLEMİ
    public void updateComputer(Computer computer) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "UPDATE Computers SET " +
                    "brand = '" + computer.getBrand() + "', " +
                    "model = '" + computer.getModel() + "', " +
                    "serial_number = '" + computer.getSerialNumber() + "' " +
                    "WHERE id = " + computer.getId();
            statement.executeUpdate(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // 4. DELETE İŞLEMİ
    public void deleteComputer(int id) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM Computers WHERE id = " + id;
            statement.executeUpdate(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
}