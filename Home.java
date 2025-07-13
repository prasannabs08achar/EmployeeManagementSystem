package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends JFrame implements ActionListener {
    private Image img;

    Home() {
        setTitle("Home Page");
        setSize(1500, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);
        ImageIcon backgroundImage = new ImageIcon(ClassLoader.getSystemResource("splashlogo.jpg"));
        img = backgroundImage.getImage();

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (img != null) {
                    g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setLayout(null);
        setContentPane(backgroundPanel);

        JMenuBar menu = new JMenuBar();
        JMenu profileMenu = new JMenu("Profile");
        profileMenu.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));

        JMenuItem createProfileItem = new JMenuItem("Create Profile");
        createProfileItem.addActionListener(this);
        createProfileItem.setForeground(Color.GRAY);
        createProfileItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        JMenuItem viewProfileItem = new JMenuItem("View Profile");
        viewProfileItem.addActionListener(this);
        viewProfileItem.setForeground(Color.GRAY);
        viewProfileItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        profileMenu.add(createProfileItem);
        profileMenu.add(viewProfileItem);

        JMenu manageMenu = new JMenu("Manage");
        manageMenu.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));

        JMenuItem updateDetailsItem = new JMenuItem("Update Details");
        updateDetailsItem.addActionListener(this);
        updateDetailsItem.setForeground(Color.GRAY);
        updateDetailsItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        manageMenu.add(updateDetailsItem);

        JMenu attendanceMenu = new JMenu("Attendance");
        attendanceMenu.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));

        JMenuItem takeAttendanceItem = new JMenuItem("Take Attendance");
        takeAttendanceItem.addActionListener(this);
        takeAttendanceItem.setForeground(Color.GRAY);
        takeAttendanceItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        JMenuItem viewAttendanceItem = new JMenuItem("View Attendance");
        viewAttendanceItem.addActionListener(this);
        viewAttendanceItem.setForeground(Color.GRAY);
        viewAttendanceItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        attendanceMenu.add(takeAttendanceItem);
        attendanceMenu.add(viewAttendanceItem);



        JMenu salaryMenu = new JMenu("Salary");
        salaryMenu.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));

        

        JMenuItem generateSalarySlipItem = new JMenuItem("Generate Salary Slip");
        generateSalarySlipItem.addActionListener(this);
        generateSalarySlipItem.setForeground(Color.GRAY);
        generateSalarySlipItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        
        salaryMenu.add(generateSalarySlipItem);

        JMenu deleteMenu = new JMenu("Delete");
        deleteMenu.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));

        JMenuItem removeEmployeeItem = new JMenuItem("Remove Employee");
        removeEmployeeItem.addActionListener(this);
        removeEmployeeItem.setForeground(Color.GRAY);
        removeEmployeeItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        deleteMenu.add(removeEmployeeItem);

        JMenu exitMenu = new JMenu("Exit");
        exitMenu.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));

        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(this);
        logoutItem.setForeground(Color.GRAY);
        logoutItem.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));

        exitMenu.add(logoutItem);

        menu.add(profileMenu);
        menu.add(manageMenu);
        menu.add(attendanceMenu);
//        menu.add(leaveMenu);
        menu.add(salaryMenu);
        menu.add(deleteMenu);
        menu.add(exitMenu);

        setJMenuBar(menu);
        menu.setBounds(0, 0, 490, 30);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();

        switch (actionCommand) {
            case "Create Profile":
                new AddEmployee();
                break;
            case "View Profile":
                new ViewEmployee();
                break;
            case "Update Details":
                new UpdateEmployee();
                break;
            case "Take Attendance":
                new TakeAttendence();
                break;
            case "View Attendance":
             new ViewAttendance();
                break;

           
            case "Generate Salary Slip":
                new SalarySlip();
                break;
            case "Remove Employee":
                new RemoveEmployee();
                break;
            case "Logout":
                new LogoutPage();
                break;
            default:
                break;
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}
