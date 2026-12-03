package controller;

import view.CourseView;
import database.DatabaseConnection;
import javax.swing.*;
import java.sql.*;

public class CourseController {
    private CourseView view;

    public CourseController(CourseView view) {
        this.view = view;
        loadTable();
        view.btnAdd.addActionListener(e -> addCourse());
        view.btnUpdate.addActionListener(e -> updateCourse());
        view.btnDelete.addActionListener(e -> deleteCourse());
        view.btnSearch.addActionListener(e -> searchCourse());
        view.btnClear.addActionListener(e -> clearForm());
        
        view.table.getSelectionModel().addListSelectionListener(e -> {
            int row = view.table.getSelectedRow();
            if(row >= 0) {
                view.txtId.setText(view.table.getValueAt(row, 0).toString());
                view.txtCourseName.setText(view.table.getValueAt(row, 1).toString());
            }
        });
    }

    private void addCourse() {
        if(view.txtCourseName.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(view, "Course name is required!"); return; }
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO courses (course_name) VALUES (?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtCourseName.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Course Added!"); clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void updateCourse() {
        if(view.txtId.getText().trim().isEmpty()) return;
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE courses SET course_name=? WHERE course_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtCourseName.getText());
            pst.setInt(2, Integer.parseInt(view.txtId.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Course Updated!"); clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void deleteCourse() {
        if(view.txtId.getText().trim().isEmpty()) return;
        if(JOptionPane.showConfirmDialog(view, "Delete this course?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM courses WHERE course_id=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(view.txtId.getText()));
                pst.executeUpdate(); clearForm(); loadTable();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
        }
    }

    private void searchCourse() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM courses WHERE course_name LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + view.txtSearch.getText() + "%");
            ResultSet rs = pst.executeQuery();
            view.model.setRowCount(0);
            while(rs.next()) { view.model.addRow(new Object[]{rs.getInt("course_id"), rs.getString("course_name")}); }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void loadTable() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM courses");
            view.model.setRowCount(0);
            while(rs.next()) { view.model.addRow(new Object[]{rs.getInt("course_id"), rs.getString("course_name")}); }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void clearForm() { view.txtId.setText(""); view.txtCourseName.setText(""); }
}