package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentView extends JPanel {
    public JTextField txtId, txtFirstName, txtLastName, txtEmail, txtPhone, txtSearch;
    public JComboBox<String> cmbDept;
    public JButton btnAdd, btnUpdate, btnDelete, btnSearch, btnClear;
    public JTable table;
    public DefaultTableModel model;

    public StudentView() {
        setLayout(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        txtId = new JTextField(); txtId.setEnabled(false);
        txtFirstName = new JTextField(); txtLastName = new JTextField();
        txtEmail = new JTextField(); txtPhone = new JTextField();
        cmbDept = new JComboBox<>(new String[]{"1 - CS", "2 - IT"});
        
        formPanel.add(new JLabel("ID:")); formPanel.add(txtId);
        formPanel.add(new JLabel("First Name:")); formPanel.add(txtFirstName);
        formPanel.add(new JLabel("Last Name:")); formPanel.add(txtLastName);
        formPanel.add(new JLabel("Email:")); formPanel.add(txtEmail);
        formPanel.add(new JLabel("Phone:")); formPanel.add(txtPhone);
        formPanel.add(new JLabel("Department:")); formPanel.add(cmbDept);
        add(formPanel, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel();
        btnAdd = new JButton("Add"); btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete"); btnClear = new JButton("Clear");
        txtSearch = new JTextField(15); btnSearch = new JButton("Search");
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        btnPanel.add(new JLabel("Search:")); btnPanel.add(txtSearch); btnPanel.add(btnSearch);
        add(btnPanel, BorderLayout.CENTER);

        model = new DefaultTableModel(new String[]{"ID", "First Name", "Last Name", "Email", "Phone", "Dept ID"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.SOUTH);
    }
}
