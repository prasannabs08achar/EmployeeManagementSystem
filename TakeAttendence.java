package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.*;

public class TakeAttendence extends JFrame implements ActionListener {
    private Choice cEmpId;
    private JButton present, absent;
    private JLabel lblname;

    public TakeAttendence() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel labelempId = new JLabel("Employee Id");
        labelempId.setBounds(50, 50, 150, 30);
        labelempId.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelempId);

        cEmpId = new Choice();
        cEmpId.setBounds(200, 50, 150, 30);
        add(cEmpId);

        fetchEmployeeIds(); // Populate the Choice with employee IDs

        JLabel labelname = new JLabel("Name:");
        labelname.setBounds(50, 100, 150, 30);
        labelname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelname);

        lblname = new JLabel();
        lblname.setBounds(200, 100, 150, 30);
        lblname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(lblname);

        present = new JButton("Present");
        present.setBounds(80, 200, 120, 30);
        present.setBackground(Color.BLACK);
        present.setForeground(Color.WHITE);
        present.setFont(new Font("Arial", Font.PLAIN, 20));
        present.addActionListener(this);
        add(present);

        absent = new JButton("Absent");
        absent.setBounds(220, 200, 100, 30);
        absent.setBackground(Color.BLACK);
        absent.setForeground(Color.WHITE);
        absent.setFont(new Font("Arial", Font.PLAIN, 20));
        absent.addActionListener(this);
        add(absent);

        cEmpId.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                if (ie.getStateChange() == ItemEvent.SELECTED) {
                    fetchEmployeeDetails(cEmpId.getSelectedItem());
                }
            }
        });

        setSize(600, 400);
        setLocation(300, 150);
        setVisible(true);

        // Initially fetch details for the first employee ID in the Choice
        if (cEmpId.getItemCount() > 0) {
            fetchEmployeeDetails(cEmpId.getItem(0)); // Fetch details for the first item
        }
    }

    // Method to fetch employee IDs and populate the Choice component
    private void fetchEmployeeIds() {
        try {
            Con c = new Con();
            String query = "select empid from employeedetails";
            ResultSet rs = c.getStatement().executeQuery(query);
            while (rs.next()) {
                cEmpId.add(rs.getString("empid"));
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to fetch and display employee details based on selected employee ID
    private void fetchEmployeeDetails(String empid) {
        try {
            Con c = new Con();
            String query = "select * from employeedetails where empid = ?";
            PreparedStatement pstmt = c.getConnection().prepareStatement(query);
            pstmt.setString(1, empid);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                lblname.setText(rs.getString("name"));
            } else {
                // If no employee found, clear the labels
                lblname.setText("");
                JOptionPane.showMessageDialog(null, "Employee ID not found");
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new TakeAttendence();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String empid = cEmpId.getSelectedItem();
        String status = "";
        if (e.getSource() == present) {
            status = "Present";
        } else if (e.getSource() == absent) {
            status = "Absent";
        }

        try {
            Con c = new Con();
            String query = "insert into attendenceemp(empid, status, date) values (?, ?, ?)";
            PreparedStatement pstmt = c.getConnection().prepareStatement(query);
            pstmt.setString(1, empid);
            pstmt.setString(2, status);
            pstmt.setDate(3, new java.sql.Date(System.currentTimeMillis()));
            pstmt.executeUpdate();
            c.close();
            JOptionPane.showMessageDialog(null, "Attendance marked successfully");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
