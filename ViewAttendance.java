package employee.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewAttendance extends JFrame {

    private JTable table;

    public ViewAttendance() {
        // Set the background color of the content pane
        getContentPane().setBackground(Color.WHITE);
        
        // Fetch attendance data and create a table model
        DefaultTableModel model = fetchAttendanceData();

        // Create a JTable with the table model
        table = new JTable(model);

        // Create a JScrollPane and add the JTable to it
        JScrollPane scrollPane = new JScrollPane(table);

        // Set preferred size for scroll pane (optional, but recommended)
        scrollPane.setPreferredSize(new Dimension(600, 400));

        // Add the JScrollPane to the frame's content pane
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Set frame properties
        setTitle("View Attendance");
        setSize(700, 600);
        setLocationRelativeTo(null); // Center the frame on the screen
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit application when frame is closed
        setVisible(true);
    }

    // Method to fetch attendance data from the database and return a table model
    private DefaultTableModel fetchAttendanceData() {
        // Define column names for the table
        String[] columnNames = {"Employee ID", "Status", "Date"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        // Connect to the database and fetch attendance records
        try {
            Con c = new Con();
            String query = "select * from attendenceemp";
            ResultSet rs = c.getStatement().executeQuery(query);

            // Iterate through the result set and add rows to the table model
            while (rs.next()) {
                String empId = rs.getString("empid");
                String status = rs.getString("status");
                String date = rs.getDate("date").toString();
                model.addRow(new Object[]{empId, status, date});
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
        return model;
    }

    // Main method to create and display the ViewAttendance frame
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ViewAttendance();
        });
    }
}
