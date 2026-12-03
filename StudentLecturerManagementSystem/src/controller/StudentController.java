package controller;

import view.StudentView;
import database.DatabaseConnection;
import javax.swing.*;
import java.sql.*;

public class StudentController {
    private StudentView view;

    public StudentController(StudentView view) {
        this.view = view;
        loadTable();
        view.btnAdd.addActionListener(e -> addStudent());
        view.btnUpdate.addActionListener(e -> updateStudent());
        view.btnDelete.addActionListener(e -> deleteStudent());
        view.btnSearch.addActionListener(e -> searchStudent());
        view.btnClear.addActionListener(e -> clearForm());
        
        view.table.getSelectionModel().addListSelectionListener(e -> {
            int row = view.table.getSelectedRow();
            if(row >= 0) {
                view.txtId.setText(view.table.getValueAt(row, 0).toString());
                view.txtFirstName.setText(view.table.getValueAt(row, 1).toString());
                view.txtLastName.setText(view.table.getValueAt(row, 2).toString());
                view.txtEmail.setText(view.table.getValueAt(row, 3).toString());
                view.txtPhone.setText(view.table.getValueAt(row, 4).toString());
            }
        });
    }

    private void addStudent() {
        if(view.txtFirstName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "First Name is required!"); return;
        }
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO students (first_name, last_name, email, phone, dept_id) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtFirstName.getText());
            pst.setString(2, view.txtLastName.getText());
            pst.setString(3, view.txtEmail.getText());
            pst.setString(4, view.txtPhone.getText());
            pst.setInt(5, 1); 
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Student Added!");
            clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void updateStudent() {
        if(view.txtId.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(view, "Select a student to update!"); return; }
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE students SET first_name=?, last_name=?, email=?, phone=? WHERE student_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtFirstName.getText());
            pst.setString(2, view.txtLastName.getText());
            pst.setString(3, view.txtEmail.getText());
            pst.setString(4, view.txtPhone.getText());
            pst.setInt(5, Integer.parseInt(view.txtId.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Student Updated!");
            clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void deleteStudent() {
        if(view.txtId.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(view, "Select a student to delete!"); return; }
        if(JOptionPane.showConfirmDialog(view, "Are you sure?", "Confirm Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM students WHERE student_id=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(view.txtId.getText()));
                pst.executeUpdate();
                JOptionPane.showMessageDialog(view, "Student Deleted!");
                clearForm(); loadTable();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
        }
    }

    private void searchStudent() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM students WHERE first_name LIKE ? OR email LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + view.txtSearch.getText() + "%");
            pst.setString(2, "%" + view.txtSearch.getText() + "%");
            ResultSet rs = pst.executeQuery();
            view.model.setRowCount(0);
            while(rs.next()) {
                view.model.addRow(new Object[]{rs.getInt("student_id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("phone"), rs.getInt("dept_id")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void loadTable() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            view.model.setRowCount(0);
            while(rs.next()) {
                view.model.addRow(new Object[]{rs.getInt("student_id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("phone"), rs.getInt("dept_id")});
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void clearForm() {
        view.txtId.setText(""); view.txtFirstName.setText(""); view.txtLastName.setText("");
        view.txtEmail.setText(""); view.txtPhone.setText("");
    }
}