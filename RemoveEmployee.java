package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RemoveEmployee extends JFrame implements ActionListener {

    private Choice cEmpId;
    private JButton delete, back;
    private JLabel lblname, lblphone, lblemail;

    public RemoveEmployee() {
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

        JLabel labelname = new JLabel("Name");
        labelname.setBounds(50, 100, 100, 30);
        labelname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelname);

        lblname = new JLabel();
        lblname.setBounds(200, 100, 150, 30);
        lblname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(lblname);

        JLabel labelphone = new JLabel("Phone");
        labelphone.setBounds(50, 150, 100, 30);
        labelphone.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelphone);

        lblphone = new JLabel();
        lblphone.setBounds(200, 150, 150, 30);
        lblphone.setFont(new Font("Arial", Font.PLAIN, 20));
        add(lblphone);

        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(50, 200, 100, 30);
        labelemail.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelemail);

        lblemail = new JLabel();
        lblemail.setBounds(200, 200, 250, 30);
        lblemail.setFont(new Font("Arial", Font.PLAIN, 20));
        add(lblemail);

        cEmpId.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                if (ie.getStateChange() == ItemEvent.SELECTED) {
                    fetchEmployeeDetails(cEmpId.getSelectedItem());
                }
            }
        });

        delete = new JButton("Delete");
        delete.setBounds(80, 300, 100, 30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.setFont(new Font("Arial", Font.PLAIN, 20));
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(220, 300, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Arial", Font.PLAIN, 20));
        back.addActionListener(this);
        add(back);

        setSize(1000, 400);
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
                lblphone.setText(rs.getString("phone"));
                lblemail.setText(rs.getString("email"));
            } else {
                // If no employee found, clear the labels
                lblname.setText("");
                lblphone.setText("");
                lblemail.setText("");
                JOptionPane.showMessageDialog(null, "Employee ID not found");
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to delete the selected employee
    private void deleteEmployee() {
        String empid = cEmpId.getSelectedItem();
        try {
            Con c = new Con();
            String query = "delete from employeedetails where empid = ?";
            PreparedStatement pstmt = c.getConnection().prepareStatement(query);
            pstmt.setString(1, empid);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Employee Information Deleted Successfully");
//            setVisible(false);
//            new Home();
dispose();
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            deleteEmployee();
        } else {
//            setVisible(false);
dispose();
//            new Home();
        }
    }

    public static void main(String[] args) {
        new RemoveEmployee();
    }
}
