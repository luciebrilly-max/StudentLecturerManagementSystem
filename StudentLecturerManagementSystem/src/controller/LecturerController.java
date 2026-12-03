package controller;

import view.LecturerView;
import database.DatabaseConnection;
import javax.swing.*;
import java.sql.*;

public class LecturerController {
    private LecturerView view;

    public LecturerController(LecturerView view) {
        this.view = view;
        loadTable();
        view.btnAdd.addActionListener(e -> addLecturer());
        view.btnUpdate.addActionListener(e -> updateLecturer());
        view.btnDelete.addActionListener(e -> deleteLecturer());
        view.btnSearch.addActionListener(e -> searchLecturer());
        view.btnClear.addActionListener(e -> clearForm());
        
        view.table.getSelectionModel().addListSelectionListener(e -> {
            int row = view.table.getSelectedRow();
            if(row >= 0) {
                view.txtId.setText(view.table.getValueAt(row, 0).toString());
                view.txtLecturerName.setText(view.table.getValueAt(row, 1).toString());
                view.txtEmail.setText(view.table.getValueAt(row, 2).toString());
            }
        });
    }

    private void addLecturer() {
        if(view.txtLecturerName.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(view, "Name is required!"); return; }
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO lecturers (first_name, email, dept_id) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtLecturerName.getText());
            pst.setString(2, view.txtEmail.getText());
            pst.setInt(3, 1); 
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Lecturer Added!"); clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void updateLecturer() {
        if(view.txtId.getText().trim().isEmpty()) return;
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE lecturers SET first_name=?, email=? WHERE lecturer_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtLecturerName.getText());
            pst.setString(2, view.txtEmail.getText());
            pst.setInt(3, Integer.parseInt(view.txtId.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Lecturer Updated!"); clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void deleteLecturer() {
        if(view.txtId.getText().trim().isEmpty()) return;
        if(JOptionPane.showConfirmDialog(view, "Delete this lecturer?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM lecturers WHERE lecturer_id=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(view.txtId.getText()));
                pst.executeUpdate(); clearForm(); loadTable();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
        }
    }

    private void searchLecturer() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM lecturers WHERE first_name LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + view.txtSearch.getText() + "%");
            ResultSet rs = pst.executeQuery();
            view.model.setRowCount(0);
            while(rs.next()) { view.model.addRow(new Object[]{rs.getInt("lecturer_id"), rs.getString("first_name"), rs.getString("email"), rs.getInt("dept_id")}); }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void loadTable() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM lecturers");
            view.model.setRowCount(0);
            while(rs.next()) { view.model.addRow(new Object[]{rs.getInt("lecturer_id"), rs.getString("first_name"), rs.getString("email"), rs.getInt("dept_id")}); }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void clearForm() { view.txtId.setText(""); view.txtLecturerName.setText(""); view.txtEmail.setText(""); }
}