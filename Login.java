package employee.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField tfu;
    JPasswordField tfp;

    Login() {
        this.getContentPane().setBackground(Color.BLACK);
        this.setSize(1500, 800);
        this.setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        JLabel lbllog = new JLabel("LOGIN HERE");
        lbllog.setBounds(680, 250, 200, 75);
        lbllog.setFont(new Font("Arial", Font.BOLD, 18));
        lbllog.setForeground(Color.WHITE);
        add(lbllog);

        JLabel lblu = new JLabel("Username");
        lblu.setBounds(600, 300, 250, 75);
        lblu.setFont(new Font("Arial", Font.BOLD, 15));
        lblu.setForeground(Color.WHITE);
        add(lblu);

        tfu = new JTextField();
        tfu.setBounds(600, 350, 300, 37);
        tfu.setFont(new Font("Arial", Font.BOLD, 17));
        add(tfu);

        JLabel lblp = new JLabel("Password");
        lblp.setBounds(600, 365, 250, 75);
        lblp.setFont(new Font("Arial", Font.BOLD, 15));
        lblp.setForeground(Color.WHITE);
        add(lblp);

        tfp = new JPasswordField();
        tfp.setBounds(600, 416, 300, 37);
        tfp.setFont(new Font("Arial", Font.BOLD, 17));
        add(tfp);

        JButton btn2 = new JButton("Login");
        btn2.setBounds(600, 479, 145, 37);
        btn2.setFont(new Font("Arial", Font.BOLD, 15));
        btn2.addActionListener(this);
        btn2.setFocusable(false);
        add(btn2);

        JButton btn3 = new JButton("Cancel");
        btn3.setBounds(755, 479, 145, 37);
        btn3.setFont(new Font("Arial", Font.BOLD, 15));
        btn3.addActionListener(this);
        btn3.setFocusable(false);
        add(btn3);

        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getActionCommand().equals("Login")) {
                String username = tfu.getText();
                char[] passwordChars = tfp.getPassword();
                String password = new String(passwordChars);

                Con c = new Con();
                String query = "select * from login where username='" + username + "' and password='" + password + "'";
                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new Home();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }
            } else if (e.getActionCommand().equals("Cancel")) {
//                setVisible(false);
dispose();
                new Splash();
            }
        } catch (SQLException | HeadlessException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
