package employee.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ViewEmployee extends JFrame implements ActionListener {
    JTextField searchField;
    JButton searchButton, btnBack;
    JPanel mainPanel, detailsPanel;
    JTable table;
    DefaultTableModel model;

    ViewEmployee() {
        this.setTitle("View Employees");
        this.setLayout(new BorderLayout());
        this.setSize(1200, 600); // Increased width to accommodate both views
        this.setLocationRelativeTo(null); // Centered on screen
        this.setResizable(false);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("View Employee Details", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.RED);
        this.add(title, BorderLayout.NORTH);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        JLabel searchLabel = new JLabel("Search by EmpID: ");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(searchLabel);

        searchField = new JTextField(15);
        searchField.setFont(new Font("Arial", Font.PLAIN, 20));
        topPanel.add(searchField);

        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 15));
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusable(false);
        searchButton.addActionListener(this);
        topPanel.add(searchButton);

        this.add(topPanel, BorderLayout.NORTH);

        // Table Panel
        mainPanel = new JPanel(new BorderLayout());
        String[] columnNames = {
                "EmpID", "Name", "Father's Name", "Age", "Phone", "Email",
                "Address", "Gender", "DOB", "Salary", "Education", "Aadhaar", "Designation"
        };
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        this.add(mainPanel, BorderLayout.CENTER);

        // Details Panel
        detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        JScrollPane detailsScrollPane = new JScrollPane(detailsPanel);
        detailsScrollPane.setPreferredSize(new Dimension(400, 600)); // Adjust size as needed

        this.add(detailsScrollPane, BorderLayout.EAST);

        btnBack = new JButton("Back");
        btnBack.setFont(new Font("Arial", Font.BOLD, 15));
        btnBack.setBackground(Color.BLACK);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusable(false);
        btnBack.addActionListener(e -> {
//            setVisible(false);
dispose();
//            new Home();
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnBack);
        this.add(bottomPanel, BorderLayout.SOUTH);

        this.setVisible(true);
        loadEmployeeDetails(); // Load all employees initially
    }

    private void loadEmployeeDetails() {
        model.setRowCount(0); // Clear existing data
        try {
            Con conn = new Con();
            String query = "SELECT * FROM employeedetails";
            ResultSet rs = conn.s.executeQuery(query);

            while (rs.next()) {
                String empid = rs.getString("empid");
                String name = rs.getString("name");
                String fname = rs.getString("fname");
                String age = rs.getString("age");
                String phone = rs.getString("phone");
                String email = rs.getString("email");
                String address = rs.getString("address");
                String gender = rs.getString("gender");
                String dob = rs.getString("dob");
                String salary = rs.getString("salary");
                String education = rs.getString("education");
                String aadhaar = rs.getString("Aadhaar");
                String designation = rs.getString("designation");

                Object[] rowData = {empid, name, fname, age, phone, email, address, gender, dob, salary, education, aadhaar, designation};
                model.addRow(rowData);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ViewEmployee.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void searchEmployee(String empID) {
        detailsPanel.removeAll(); // Clear existing details

        try {
            Con conn = new Con();
            String query = "SELECT * FROM employeedetails WHERE empid = ?";
            PreparedStatement pst = conn.getConnection().prepareStatement(query); // Use the Connection object
            pst.setString(1, empID);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                detailsPanel.add(createDetailLabel("EmpID", rs.getString("empid")));
                detailsPanel.add(createDetailLabel("Name", rs.getString("name")));
                detailsPanel.add(createDetailLabel("Father's Name", rs.getString("fname")));
                detailsPanel.add(createDetailLabel("Age", rs.getString("age")));
                detailsPanel.add(createDetailLabel("Phone", rs.getString("phone")));
                detailsPanel.add(createDetailLabel("Email", rs.getString("email")));
                detailsPanel.add(createDetailLabel("Address", rs.getString("address")));
                detailsPanel.add(createDetailLabel("Gender", rs.getString("gender")));
                detailsPanel.add(createDetailLabel("DOB", rs.getString("dob")));
                detailsPanel.add(createDetailLabel("Salary", rs.getString("salary")));
                detailsPanel.add(createDetailLabel("Education", rs.getString("education")));
                detailsPanel.add(createDetailLabel("Aadhaar", rs.getString("Aadhaar")));
                detailsPanel.add(createDetailLabel("Designation", rs.getString("designation")));

                detailsPanel.revalidate();
                detailsPanel.repaint();
            } else {
                JOptionPane.showMessageDialog(this, "No data found for EmpID: " + empID, "No Data Found", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ViewEmployee.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private JLabel createDetailLabel(String fieldName, String value) {
        JLabel label = new JLabel(fieldName + ": " + value);
        label.setFont(new Font("Arial", Font.PLAIN, 20));
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return label;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String empID = searchField.getText().trim();
            if (!empID.isEmpty()) {
                searchEmployee(empID);
            }
        }
    }

    public static void main(String[] args) {
        new ViewEmployee();
    }
}