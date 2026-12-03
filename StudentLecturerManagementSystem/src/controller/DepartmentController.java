package controller;

import view.DepartmentView;
import database.DatabaseConnection;
import javax.swing.*;
import java.sql.*;

public class DepartmentController {
    private DepartmentView view;

    public DepartmentController(DepartmentView view) {
        this.view = view;
        loadTable();
        view.btnAdd.addActionListener(e -> addDept());
        view.btnUpdate.addActionListener(e -> updateDept());
        view.btnDelete.addActionListener(e -> deleteDept());
        view.btnSearch.addActionListener(e -> searchDept());
        view.btnClear.addActionListener(e -> clearForm());
        
        view.table.getSelectionModel().addListSelectionListener(e -> {
            int row = view.table.getSelectedRow();
            if(row >= 0) {
                view.txtId.setText(view.table.getValueAt(row, 0).toString());
                view.txtDeptName.setText(view.table.getValueAt(row, 1).toString());
            }
        });
    }

    private void addDept() {
        if(view.txtDeptName.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(view, "Department name is required!"); return; }
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO departments (dept_name) VALUES (?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtDeptName.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Department Added!"); clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void updateDept() {
        if(view.txtId.getText().trim().isEmpty()) return;
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE departments SET dept_name=? WHERE dept_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtDeptName.getText());
            pst.setInt(2, Integer.parseInt(view.txtId.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(view, "Department Updated!"); clearForm(); loadTable();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void deleteDept() {
        if(view.txtId.getText().trim().isEmpty()) return;
        if(JOptionPane.showConfirmDialog(view, "Delete this department?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM departments WHERE dept_id=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(view.txtId.getText()));
                pst.executeUpdate(); clearForm(); loadTable();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
        }
    }

    private void searchDept() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM departments WHERE dept_name LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + view.txtSearch.getText() + "%");
            ResultSet rs = pst.executeQuery();
            view.model.setRowCount(0);
            while(rs.next()) { view.model.addRow(new Object[]{rs.getInt("dept_id"), rs.getString("dept_name")}); }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void loadTable() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM departments");
            view.model.setRowCount(0);
            while(rs.next()) { view.model.addRow(new Object[]{rs.getInt("dept_id"), rs.getString("dept_name")}); }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage()); }
    }

    private void clearForm() { view.txtId.setText(""); view.txtDeptName.setText(""); }
}