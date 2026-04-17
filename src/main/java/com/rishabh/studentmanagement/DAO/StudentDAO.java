package com.rishabh.studentmanagement.DAO;

import com.rishabh.studentmanagement.Config.DBConnection;
import com.rishabh.studentmanagement.Entity.Student;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    // CREATE
    public void addStudent(Student student) {
        String query = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());

            ps.executeUpdate();
            System.out.println("Student added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void getAllStudents() {
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("email") + " " +
                                rs.getInt("age")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateStudent(int id, String name) {
        String query = "UPDATE students SET name=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Student updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Student deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
