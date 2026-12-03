package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EnrollmentView extends JPanel {
    public JComboBox<String> cmbStudent, cmbCourse;
    public JButton btnEnroll;
    public JTable tableEnroll, tableStats;
    public DefaultTableModel modelEnroll, modelStats;

    public EnrollmentView() {
        setLayout(new GridLayout(2, 1)); 

        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel formPanel = new JPanel(new FlowLayout());
        cmbStudent = new JComboBox<>(new String[]{"1 - John Doe", "2 - Jane Smith"});
        cmbCourse = new JComboBox<>(new String[]{"1 - Adv Programming", "2 - DB Systems"});
        btnEnroll = new JButton("Enroll Student");
        formPanel.add(new JLabel("Student:")); formPanel.add(cmbStudent);
        formPanel.add(new JLabel("Course:")); formPanel.add(cmbCourse);
        formPanel.add(btnEnroll);
        topPanel.add(formPanel, BorderLayout.NORTH);

        modelEnroll = new DefaultTableModel(new String[]{"Enroll ID", "Student Name", "Course Name", "Date"}, 0);
        tableEnroll = new JTable(modelEnroll);
        topPanel.add(new JScrollPane(tableEnroll), BorderLayout.CENTER);
        add(topPanel);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(new JLabel("STATISTICAL SUMMARY: Students per Course"), BorderLayout.NORTH);
        modelStats = new DefaultTableModel(new String[]{"Course Name", "Total Enrollments"}, 0);
        tableStats = new JTable(modelStats);
        bottomPanel.add(new JScrollPane(tableStats), BorderLayout.CENTER);
        add(bottomPanel);
    }
}