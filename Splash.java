package employee.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Splash extends JFrame implements ActionListener {

    public Splash() {
      
        setTitle("EMPLOYEE MANAGEMENT SYSTEM");
        setSize(1200, 700);
        setLocation(180,60);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load background image
        ImageIcon backgroundImage = new ImageIcon(ClassLoader.getSystemResource("splashlogo.jpg"));
        Image img = backgroundImage.getImage();

        // Create panel with custom painting for background image
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null);

        // Heading label
        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        heading.setBounds(150, 50, 900, 90); // Adjusted bounds for better centering
        heading.setFont(new Font("Arial", Font.BOLD, 50)); // Adjusted font size
        heading.setForeground(Color.WHITE);
        backgroundPanel.add(heading);

        // Continue button
        JButton btn = new JButton("CLICK HERE TO CONTINUE");
        btn.setBounds(475, 500, 250, 50); // Adjusted bounds for better placement
        btn.setBackground(new Color(0, 0, 0, 150)); // Semi-transparent black background
        btn.setForeground(Color.WHITE);
        btn.setFocusable(false);
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.addActionListener(this);
        backgroundPanel.add(btn);

        // Set the content pane and make the frame visible
        setContentPane(backgroundPanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        
        setVisible(true);
        
        new Login(); 
    }

    public static void main(String[] args) {
        new Splash(); 
    }
}
