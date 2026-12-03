package controller;
import view.LoginView;


public class Main {
	
	    public static void main(String[] args) {
	        try {
	            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
	        } catch (Exception e) { e.printStackTrace(); }

	        LoginView loginView = new LoginView();
	        new LoginController(loginView);
	        loginView.setVisible(true);
	    }
	}


