package view;
import controller.*;
import javax.swing.*;

public class DashboardView extends JFrame {
    private JDesktopPane desktopPane;

    public DashboardView() {
        setTitle("UNILAK - Management System Dashboard");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        desktopPane = new JDesktopPane();
        setContentPane(desktopPane);

        JMenuBar menuBar = new JMenuBar();
        
        JMenu m1 = new JMenu("Students");
        JMenuItem m1i = new JMenuItem("Manage Students");
        m1.add(m1i);
        
        JMenu m2 = new JMenu("Lecturers");
        JMenuItem m2i = new JMenuItem("Manage Lecturers");
        m2.add(m2i);

        JMenu m3 = new JMenu("Departments");
        JMenuItem m3i = new JMenuItem("Manage Departments");
        m3.add(m3i);

        JMenu m4 = new JMenu("Courses");
        JMenuItem m4i = new JMenuItem("Manage Courses");
        m4.add(m4i);

        JMenu m5 = new JMenu("Enrollments");
        JMenuItem m5i = new JMenuItem("Manage Enrollments & Stats");
        m5.add(m5i);

        menuBar.add(m1); menuBar.add(m2); menuBar.add(m3); menuBar.add(m4); menuBar.add(m5);
        setJMenuBar(menuBar);

        
        
        m1i.addActionListener(e -> { StudentView v = new StudentView(); new StudentController(v); openModule(v); });
        m2i.addActionListener(e -> { LecturerView v = new LecturerView(); new LecturerController(v); openModule(v); });
        m3i.addActionListener(e -> { DepartmentView v = new DepartmentView(); new DepartmentController(v); openModule(v); });
        m4i.addActionListener(e -> { CourseView v = new CourseView(); new CourseController(v); openModule(v); });
        m5i.addActionListener(e -> { EnrollmentView v = new EnrollmentView(); new EnrollmentController(v); openModule(v); });
    }

    private void openModule(JPanel panel) {
        JInternalFrame frame = new JInternalFrame(panel.getClass().getSimpleName(), true, true, true, true);
        frame.add(panel);
        frame.pack();
        desktopPane.add(frame);
        frame.setVisible(true);
    }
}
