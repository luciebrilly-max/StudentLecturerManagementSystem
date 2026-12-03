package controller;

import view.EnrollmentView;
import database.DatabaseConnection;
import javax.swing.*;
import java.sql.*;

public class EnrollmentController {
    private EnrollmentView view;

    public EnrollmentController(EnrollmentView view) {
        this.view = view;
        view.btnEnroll.addActionListener(e -> enrollStudent());
        loadEnrollments();
        loadStatistics();
    }

    private void enrollStudent() {
        int studentId = Integer.parseInt(view.cmbStudent.getSelectedItem().toString().split(" - ")[0]);
        int courseId = Integer.parseInt(view.cmbCourse.getSelectedItem().toString().split(" - ")[0]);

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO enrollments (student_id, course_id, enrollment_date) VALUES (?, ?, CURDATE())";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, courseId);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Student Enrolled Successfully!");
            loadEnrollments();
            loadStatistics(); 
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void loadEnrollments() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT e.enrollment_id, s.first_name, c.course_name, e.enrollment_date " +
                         "FROM enrollments e JOIN students s ON e.student_id = s.student_id " +
                         "JOIN courses c ON e.course_id = c.course_id";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            view.modelEnroll.setRowCount(0);
            while(rs.next()) {
                view.modelEnroll.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDate(4)});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void loadStatistics() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT c.course_name, COUNT(e.student_id) AS total_students " +
                         "FROM courses c LEFT JOIN enrollments e ON c.course_id = e.course_id " +
                         "GROUP BY c.course_id";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            view.modelStats.setRowCount(0);
            while(rs.next()) {
                view.modelStats.addRow(new Object[]{rs.getString("course_name"), rs.getInt("total_students")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Stats Error: " + ex.getMessage()); }
    }
}