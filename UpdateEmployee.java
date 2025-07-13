package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener {

    private Choice cEmpId;
    // private JButton delete, back;
    // private JLabel lblname, lblphone, lblemail, lbldob, lblsal, lbladd, lbled, lbldes;
    private JTextField txtname, txtphone, txtemail, txtdob, txtsal, txtadd, txted, txtdes;

    private JButton btnupdate, btnback;

    public UpdateEmployee() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setTitle("Update Page");

        JLabel labelupdate = new JLabel("Update Details");
        labelupdate.setBounds(300, 30, 350, 37);
        labelupdate.setForeground(Color.RED);
        labelupdate.setFont(new Font("Arial", Font.BOLD, 32));
        add(labelupdate);

        JLabel labelempId = new JLabel("Employee Id");
        labelempId.setBounds(50, 75, 150, 30);
        labelempId.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelempId);

        cEmpId = new Choice();
        cEmpId.setBounds(200, 80, 150, 30);
        add(cEmpId);

        fetchEmployeeIds(); // Populate the Choice with employee IDs

        JLabel labelname = new JLabel("Name");
        labelname.setBounds(50, 120, 100, 30);
        labelname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelname);

        txtname = new JTextField();
        txtname.setBounds(200, 120, 150, 30);
        txtname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtname);

        JLabel labelphone = new JLabel("Phone");
        labelphone.setBounds(50, 160, 100, 30);
        labelphone.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelphone);

        txtphone = new JTextField();
        txtphone.setBounds(200, 160, 150, 30);
        txtphone.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtphone);

        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(50, 200, 100, 30);
        labelemail.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelemail);

        txtemail = new JTextField();
        txtemail.setBounds(200, 200, 250, 30);
        txtemail.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtemail);

        JLabel labeldob = new JLabel("DOB");
        labeldob.setBounds(50, 240, 100, 30);
        labeldob.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labeldob);

        txtdob = new JTextField();
        txtdob.setBounds(200, 240, 250, 30);
        txtdob.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtdob);

        JLabel labelsal = new JLabel("Salary");
        labelsal.setBounds(50, 280, 100, 30);
        labelsal.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelsal);

        txtsal = new JTextField();
        txtsal.setBounds(200, 280, 250, 30);
        txtsal.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtsal);

        JLabel labeledu = new JLabel("Education");
        labeledu.setBounds(50, 320, 100, 30);
        labeledu.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labeledu);

        txted = new JTextField();
        txted.setBounds(200, 320, 250, 30);
        txted.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txted);

        JLabel labeldes = new JLabel("Designation");
        labeldes.setBounds(50, 360, 120, 30);
        labeldes.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labeldes);

        txtdes = new JTextField();
        txtdes.setBounds(200, 360, 250, 30);
        txtdes.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtdes);

        JLabel labeladd = new JLabel("Address");
        labeladd.setBounds(50, 400, 120, 30);
        labeladd.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labeladd);

        txtadd = new JTextField();
        txtadd.setBounds(200, 400, 250, 30);
        txtadd.setFont(new Font("Arial", Font.PLAIN, 20));
        add(txtadd);

        JLabel j1 = new JLabel("If any changes?");
        j1.setBounds(160, 470, 220, 20);
        j1.setFont(new Font("Cascadia Code ExtraLight", Font.PLAIN, 14));
        add(j1);

        btnupdate = new JButton("Update");
        btnupdate.setBounds(270, 470, 100, 30);
        btnupdate.setFocusable(false);
        btnupdate.setFont(new Font("Arial", Font.PLAIN, 20));
        btnupdate.addActionListener(this);
        add(btnupdate);

        btnback = new JButton("Back");
        btnback.setBounds(380, 470, 100, 30);
        btnback.setFocusable(false);
        btnback.setFont(new Font("Arial", Font.PLAIN, 20));
        btnback.addActionListener(this);
        add(btnback);

        cEmpId.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                if (ie.getStateChange() == ItemEvent.SELECTED) {
                    fetchEmployeeDetails(cEmpId.getSelectedItem());
                }
            }
        });

        setSize(800, 600);
        setLocation(300, 50);
        setVisible(true);

        // Initially fetch details for the first employee ID in the Choice
        if (cEmpId.getItemCount() > 0) {
            fetchEmployeeDetails(cEmpId.getItem(0)); // Fetch details for the first item
        }
    }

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
                txtname.setText(rs.getString("name"));
                txtphone.setText(rs.getString("phone"));
                txtemail.setText(rs.getString("email"));
                txtdob.setText(rs.getString("dob"));
                txtsal.setText(rs.getString("salary"));
                txted.setText(rs.getString("education"));
                txtdes.setText(rs.getString("designation"));
                txtadd.setText(rs.getString("address"));
            } else {
                // If no employee found, clear the text fields
                txtname.setText("");
                txtphone.setText("");
                txtemail.setText("");
                txtdob.setText("");
                txtsal.setText("");
                txted.setText("");
                txtdes.setText("");
                txtadd.setText("");
                JOptionPane.showMessageDialog(null, "Employee ID not found");
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnupdate) {
            updateEmployeeDetails();
        } else if (e.getSource() == btnback) {
            dispose();
//            new Home(); // Assuming there is a Home class to navigate back to
        }
    }

    private void updateEmployeeDetails() {
        String empid = cEmpId.getSelectedItem();
        String name = txtname.getText();
        String phone = txtphone.getText();
        String email = txtemail.getText();
        String dob = txtdob.getText();
        String salary = txtsal.getText();
        String education = txted.getText();
        String designation = txtdes.getText();
        String address = txtadd.getText();

        try {
            Con c = new Con();
            String query = "update employeedetails set name = ?, phone = ?, email = ?, dob = ?, salary = ?, education = ?, designation = ?, address = ? where empid = ?";
            PreparedStatement pstmt = c.getConnection().prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, email);
            pstmt.setString(4, dob);
            pstmt.setString(5, salary);
            pstmt.setString(6, education);
            pstmt.setString(7, designation);
            pstmt.setString(8, address);
            pstmt.setString(9, empid);

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Employee details updated successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Error updating employee details");
            }

            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee();
    }
}
