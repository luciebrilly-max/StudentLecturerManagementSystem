package controller;

import view.LoginView;
import view.DashboardView;
import database.DatabaseConnection;
import javax.swing.*;
import java.sql.*;

public class LoginController {
    private LoginView loginView;

    public LoginController(LoginView loginView) {
        this.loginView = loginView;
        loginView.btnLogin.addActionListener(e -> authenticate());
    }

    private void authenticate() {
        String user = loginView.txtUsername.getText();
        String pass = new String(loginView.txtPassword.getPassword());
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, user);
            pst.setString(2, pass);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                JOptionPane.showMessageDialog(loginView, "Login Successful!");
                loginView.dispose();
                new DashboardView().setVisible(true); 
            } else {
                JOptionPane.showMessageDialog(loginView, "Invalid Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(loginView, "Database Error: " + ex.getMessage());
        }
    }
}