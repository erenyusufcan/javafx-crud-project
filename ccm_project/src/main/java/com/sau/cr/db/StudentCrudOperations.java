package com.sau.cr.db;

import com.sau.cr.dto.Student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class StudentCrudOperations {

    //veritabanı bağlantı bilgileri
    static final String DB_URL = "jdbc:postgresql://localhost:5432/ccm26";
    static final String USER = "postgres";
    static final String PASS = "17halit17";

    // 1. FETCH İŞLEMİ
    public Optional<Student> getStudentById(int id) {
        Student student = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            //String birleştirme
            String query = "SELECT * FROM Students WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setName(resultSet.getString("name"));
                student.setDepartment(resultSet.getString("department"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }

        if (student != null)
            return Optional.of(student);
        else
            return Optional.empty();
    }

    // 2. SAVE İŞLEMİ
    public void saveStudent(Student student) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "INSERT INTO Students (id, name, department) VALUES (" +
                    student.getId() + ", '" +
                    student.getName() + "', '" +
                    student.getDepartment() + "')";
            statement.executeUpdate(query);
            System.out.println("Öğrenci başarıyla eklendi.");
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // 3. UPDATE İŞLEMİ
    public void updateStudent(Student student) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "UPDATE Students SET " +
                    "name = '" + student.getName() + "', " +
                    "department = '" + student.getDepartment() + "' " +
                    "WHERE id = " + student.getId();
            statement.executeUpdate(query);
            System.out.println("Öğrenci bilgileri güncellendi.");
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // 4. DELETE İŞLEMİ
    public void deleteStudent(int id) {
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM Students WHERE id = " + id;
            statement.executeUpdate(query);
            System.out.println("Öğrenci silindi.");
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
}