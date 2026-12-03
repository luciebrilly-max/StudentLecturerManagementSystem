package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DepartmentView extends JPanel {
    public JTextField txtId, txtDeptName, txtSearch;
    public JButton btnAdd, btnUpdate, btnDelete, btnSearch, btnClear;
    public JTable table;
    public DefaultTableModel model;

    public DepartmentView() {
        setLayout(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        txtId = new JTextField(); txtId.setEnabled(false);
        txtDeptName = new JTextField();
        
        formPanel.add(new JLabel("ID:")); formPanel.add(txtId);
        formPanel.add(new JLabel("Department Name:")); formPanel.add(txtDeptName);
        add(formPanel, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel();
        btnAdd = new JButton("Add"); btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete"); btnClear = new JButton("Clear");
        txtSearch = new JTextField(15); btnSearch = new JButton("Search");
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        btnPanel.add(new JLabel("Search:")); btnPanel.add(txtSearch); btnPanel.add(btnSearch);
        add(btnPanel, BorderLayout.CENTER);

        model = new DefaultTableModel(new String[]{"Dept ID", "Department Name"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.SOUTH);
    }
}
