package employee.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class AddEmployee extends JFrame implements ActionListener {
    JButton btn2, btn3;
    JLabel jb1, jname, jfname, jage, jphone, jemail, jadd, jgen, jdob, jSal, jed, jadar, jdesig, jempid, jid;
    JTextField jtname, jtfname, jtage, jtphone, jtemail, jtadd, jtdob, jtSal, jtadar, jtdesig;
    JRadioButton r1, r2;
    ButtonGroup bg;
    JComboBox<String> jced;
    Random ran = new Random();
    int number = ran.nextInt(99999);

    AddEmployee() {
        this.setTitle("Add Emp");
        this.setLayout(null);
        this.getContentPane().setBackground(Color.WHITE);
        this.setSize(800, 600);
        this.setLocation(350, 50);
        this.setResizable(false);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jb1 = new JLabel("Add Employee Details");
        jb1.setBounds(240, 30, 350, 37);
        jb1.setForeground(Color.RED);
        jb1.setFont(new Font("Arial", Font.BOLD, 32));
        add(jb1);

        jname = new JLabel("Name:");
        jname.setBounds(30, 120, 90, 35);
        jname.setFont(new Font("Arial", Font.BOLD, 22));
        add(jname);

        jtname = new JTextField();
        jtname.setBounds(120, 120, 200, 35);
        jtname.setBorder(new LineBorder(Color.BLACK, 2));
        jtname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtname);

        jfname = new JLabel("Father's Name:");
        jfname.setBounds(350, 120, 190, 35);
        jfname.setFont(new Font("Arial", Font.BOLD, 22));
        add(jfname);

        jtfname = new JTextField();
        jtfname.setBounds(520, 120, 200, 35);
        jtfname.setBorder(new LineBorder(Color.BLACK, 2));
        jtfname.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtfname);

        jage = new JLabel("Age:");
        jage.setBounds(30, 165, 90, 35);
        jage.setFont(new Font("Arial", Font.BOLD, 22));
        add(jage);

        jtage = new JTextField();
        jtage.setBounds(120, 165, 200, 35);
        jtage.setBorder(new LineBorder(Color.BLACK, 2));
        jtage.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtage);

        jphone = new JLabel("Phone No:");
        jphone.setBounds(350, 165, 190, 35);
        jphone.setFont(new Font("Arial", Font.BOLD, 22));
        add(jphone);

        jtphone = new JTextField();
        jtphone.setBounds(520, 165, 200, 35);
        jtphone.setBorder(new LineBorder(Color.BLACK, 2));
        jtphone.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtphone);

        jemail = new JLabel("Email:");
        jemail.setBounds(30, 210, 90, 35);
        jemail.setFont(new Font("Arial", Font.BOLD, 22));
        add(jemail);

        jtemail = new JTextField();
        jtemail.setBounds(120, 210, 200, 35);
        jtemail.setBorder(new LineBorder(Color.BLACK, 2));
        jtemail.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtemail);

        jadd = new JLabel("Address:");
        jadd.setBounds(350, 210, 190, 35);
        jadd.setFont(new Font("Arial", Font.BOLD, 22));
        add(jadd);

        jtadd = new JTextField();
        jtadd.setBounds(520, 210, 200, 35);
        jtadd.setBorder(new LineBorder(Color.BLACK, 2));
        jtadd.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtadd);

        jgen = new JLabel("Gender:");
        jgen.setBounds(30, 255, 90, 35);
        jgen.setFont(new Font("Arial", Font.BOLD, 22));
        add(jgen);

        r1 = new JRadioButton("Male", true);
        r2 = new JRadioButton("Female");
        r1.setBounds(120, 255, 100, 35);
        r2.setBounds(220, 255, 100, 35);
        r1.setFont(new Font("Arial", Font.BOLD, 18));
        r2.setFont(new Font("Arial", Font.BOLD, 18));
        r1.setFocusable(false);
        r1.setBackground(this.getBackground());
        r2.setFocusable(false);
        r2.setBackground(this.getBackground());
        bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        add(r1);
        add(r2);

        jdob = new JLabel("Date of birth");
        jdob.setBounds(350, 255, 190, 35);
        jdob.setFont(new Font("Arial", Font.BOLD, 22));
        add(jdob);

        jtdob = new JTextField();
        jtdob.setBounds(520, 255, 200, 35);
        jtdob.setBorder(new LineBorder(Color.BLACK, 2));
        jtdob.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtdob);

        jSal = new JLabel("Salary:");
        jSal.setBounds(30, 300, 90, 35);
        jSal.setFont(new Font("Arial", Font.BOLD, 22));
        add(jSal);

        jtSal = new JTextField();
        jtSal.setBounds(120, 300, 200, 35);
        jtSal.setBorder(new LineBorder(Color.BLACK, 2));
        jtSal.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtSal);

        jed = new JLabel("Education");
        jed.setBounds(350, 300, 190, 35);
        jed.setFont(new Font("Arial", Font.BOLD, 22));
        add(jed);
        String course[] = {"B.E", "M.Tech", "B.Tech", "MBA", "BCA", "CA", "MSE"};
        jced = new JComboBox<>(course);
        jced.setBounds(520, 300, 200, 35);
        jced.setBorder(new LineBorder(Color.BLACK, 2));
        jced.setFont(new Font("Arial", Font.PLAIN, 20));
        jced.setBackground(Color.WHITE);
        add(jced);

        jadar = new JLabel("Aadhar:");
        jadar.setBounds(30, 345, 90, 35);
        jadar.setFont(new Font("Arial", Font.BOLD, 22));
        add(jadar);

        jtadar = new JTextField();
        jtadar.setBounds(120, 345, 200, 35);
        jtadar.setBorder(new LineBorder(Color.BLACK, 2));
        jtadar.setFont(new Font("Arial", Font.PLAIN, 20));
        add(jtadar);

        jdesig = new JLabel("Designation:");
        jdesig.setBounds(350, 345, 190, 35);
        jdesig.setFont(new Font("Arial", Font.BOLD, 22));
        add(jdesig);

        jtdesig = new JTextField();
        jtdesig.setBounds(520, 345, 200, 35);
        jtdesig.setBorder(new LineBorder(Color.BLACK, 2));
        jtdesig.setFont(new Font("Arial", Font.PLAIN, 20));
        jtdesig.setBackground(Color.WHITE);
        add(jtdesig);

        jempid = new JLabel("EmpID:");
        jempid.setBounds(30, 390, 90, 35);
        jempid.setFont(new Font("Arial", Font.BOLD, 22));
        add(jempid);

        jid = new JLabel("" + number);
        jid.setBounds(120, 390, 200, 35);
        jid.setFont(new Font("Arial", Font.BOLD, 22));
        add(jid);

        btn2 = new JButton("Add");
        btn2.setBounds(200, 460, 145, 37);
        btn2.setFont(new Font("Arial", Font.BOLD, 15));
        btn2.addActionListener(this);
        btn2.setFocusable(false);
        btn2.setBackground(Color.BLACK);
        btn2.setForeground(Color.WHITE);
        add(btn2);

        btn3 = new JButton("Cancel");
        btn3.setBounds(390, 460, 145, 37);
        btn3.setFont(new Font("Arial", Font.BOLD, 15));
        btn3.addActionListener(this);
        btn3.setFocusable(false);
        btn3.setBackground(Color.BLACK);
        btn3.setForeground(Color.WHITE);
        add(btn3);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        new AddEmployee();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Add")) {
            String name = jtname.getText();
            String fname = jtfname.getText();
            String age = jtage.getText();
            String phone = jtphone.getText();
            String email = jtemail.getText();
            String address = jtadd.getText();
            String dob = jtdob.getText();
            String salary = jtSal.getText();
            String education = (String) jced.getSelectedItem();
            String gender = "";

            if (r1.isSelected()) {
                gender = r1.getText();
            } else if (r2.isSelected()) {
                gender = r2.getText();
            }
            String Aadhaar = jtadar.getText();
            String designation = jtdesig.getText();
            String empid = jid.getText();

            try {
                Con conn = new Con();
                String query = "INSERT INTO employeedetails (name, fname, age, phone, email, address, dob, salary, education, gender, Aadhaar, designation, empid) VALUES ('" + name + "','" + fname + "','" + age + "','" + phone + "','" + email + "','" + address + "','" + dob + "','" + salary + "','" + education + "','" + gender + "','" + Aadhaar + "','" + designation + "','" + empid + "')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details added successfully");
//                setVisible(false);
dispose();
//                new Home();
            } catch (HeadlessException | SQLException ex) {
                Logger.getLogger(AddEmployee.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else if (e.getActionCommand().equals("Cancel")) {
            dispose();
        }
    }
}
