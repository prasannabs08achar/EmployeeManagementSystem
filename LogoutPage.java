package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LogoutPage extends JFrame implements ActionListener {
    JButton logoutButton;

    public LogoutPage() {
        setTitle("Logout");
        setSize(300, 200);
        setLocationRelativeTo(null); // Center the window
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel label = new JLabel("Are you sure you want to logout?");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);

        logoutButton = new JButton("Logout");
        logoutButton.setFocusable(false);
        logoutButton.addActionListener(this);
        panel.add(logoutButton, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == logoutButton) {
            // Perform logout actions here
            int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "Logged out successfully!");
                dispose(); // Close the current LogoutPage window
                
                new Login();
                
//                // Show the Login frame
//                Login.showLoginFrame();
            }
        }
    }

    public static void main(String[] args) {
        new LogoutPage();
    }
}
