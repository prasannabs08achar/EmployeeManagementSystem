package employee.management.system;


import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.*;

public class SalarySlip extends JFrame implements ActionListener {
    private Choice cEmpId;
    private JButton btnPrint, btnCancel;
    private JTextField txtname, txtphone, txtemail;
    private JTextArea txtSalarySlip;

    public SalarySlip() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setTitle("Salary Page");

        JLabel labelupdate = new JLabel("Salary Slip");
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
        txtname.setBorder(null); // Remove border
        add(txtname);

        JLabel labelphone = new JLabel("Phone");
        labelphone.setBounds(50, 160, 100, 30);
        labelphone.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelphone);

        txtphone = new JTextField();
        txtphone.setBounds(200, 160, 150, 30);
        txtphone.setFont(new Font("Arial", Font.PLAIN, 20));
        txtphone.setBorder(null); // Remove border
        add(txtphone);

        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(50, 200, 100, 30);
        labelemail.setFont(new Font("Arial", Font.PLAIN, 20));
        add(labelemail);

        txtemail = new JTextField();
        txtemail.setBounds(200, 200, 250, 30);
        txtemail.setFont(new Font("Arial", Font.PLAIN, 20));
        txtemail.setBorder(null); // Remove border
        add(txtemail);

        cEmpId.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                if (ie.getStateChange() == ItemEvent.SELECTED) {
                    fetchEmployeeDetails(cEmpId.getSelectedItem());
                }
            }
        });

        btnPrint = new JButton("Print");
        btnPrint.setBounds(200, 450, 100, 30);
        btnPrint.setFocusable(false);
        btnPrint.setFont(new Font("Arial", Font.PLAIN, 20));
        btnPrint.addActionListener(this);
        add(btnPrint);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(320, 450, 100, 30);
        btnCancel.setFocusable(false);
        btnCancel.setFont(new Font("Arial", Font.PLAIN, 20));
        btnCancel.addActionListener(this);
        add(btnCancel);

        txtSalarySlip = new JTextArea();
        txtSalarySlip.setBounds(50, 250, 700, 180);
        txtSalarySlip.setFont(new Font("Arial", Font.PLAIN, 16));
        txtSalarySlip.setEditable(false);
        Border border = BorderFactory.createLineBorder(Color.BLACK); // Add border to JTextArea
        txtSalarySlip.setBorder(border);
        add(txtSalarySlip);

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
            } else {
                // If no employee found, clear the text fields
                txtname.setText("");
                txtphone.setText("");
                txtemail.setText("");
                JOptionPane.showMessageDialog(null, "Employee ID not found");
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnPrint) {
            printEmployeeDetails();
        } else if (e.getSource() == btnCancel) {
            dispose();
//            new Home();
        }
    }

    private void printEmployeeDetails() {
        String empid = cEmpId.getSelectedItem();
        String name = txtname.getText();
        String phone = txtphone.getText();
        String email = txtemail.getText();

        // Fetch salary details from database
        String salary = fetchSalary(empid);

        String salarySlip = "Salary Slip:\n\nEmployee ID: " + empid +
                "\nName: " + name +
                "\nPhone: " + phone +
                "\nEmail: " + email +
                "\nSalary: " + salary;

        txtSalarySlip.setText(salarySlip);
    }

    private String fetchSalary(String empid) {
        String salary = "";
        try {
            Con c = new Con();
            String query = "select salary from employeedetails where empid = ?";
            PreparedStatement pstmt = c.getConnection().prepareStatement(query);
            pstmt.setString(1, empid);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                salary = rs.getString("salary");
            }
            c.close(); // Close the connection after use
        } catch (Exception e) {
            e.printStackTrace();
        }
        return salary;
    }

    public static void main(String[] args) {
        new SalarySlip();
    }
}
