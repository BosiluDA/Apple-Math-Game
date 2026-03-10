package com.apple.game.peripherals;

import com.apple.game.utils.UserDatabase;
import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;
import java.awt.Color;

public class SignupGUI extends JFrame {

    private JPanel panel = new JPanel();
    private JTextField usernameField = new JTextField(15);
    private JPasswordField passwordField = new JPasswordField(15);
    private JPasswordField confirmPasswordField = new JPasswordField(15);
    private JButton signupButton = new JButton("Sign Up");
    private JButton backButton = new JButton("Back to Login");

    private UserDatabase userDB = new UserDatabase();

    public SignupGUI() {
        super("🍎 Create Account - Apple Math Game");
        setSize(400, 350);
        setLocation(500, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel.setLayout(null);
        panel.setBackground(new Color(255, 255, 200));

        JLabel titleLabel = new JLabel("🍎 CREATE NEW ACCOUNT 🍎");
        titleLabel.setBounds(70, 10, 250, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel);

        // Username label and field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 60, 100, 20);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(userLabel);

        usernameField.setBounds(150, 60, 180, 25);
        panel.add(usernameField);

        // Password label and field
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 20);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(passLabel);

        passwordField.setBounds(150, 100, 180, 25);
        panel.add(passwordField);

        // Confirm password label and field
        JLabel confirmLabel = new JLabel("Confirm:");
        confirmLabel.setBounds(50, 140, 100, 20);
        confirmLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(confirmLabel);

        confirmPasswordField.setBounds(150, 140, 180, 25);
        panel.add(confirmPasswordField);

        // Password hint
        JLabel hintLabel = new JLabel("(min. 6 characters)");
        hintLabel.setBounds(150, 165, 150, 20);
        hintLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        panel.add(hintLabel);

        // Buttons
        signupButton.setBounds(90, 210, 100, 30);
        signupButton.setBackground(new Color(200, 255, 200));
        signupButton.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(signupButton);

        backButton.setBounds(200, 210, 120, 30);
        backButton.setBackground(new Color(200, 200, 255));
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(backButton);

        getContentPane().add(panel);

        // Add action listeners
        setupActions();

        setVisible(true);
    }

    private void setupActions() {
        // Sign up button action
        signupButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText().trim();
                String password = String.valueOf(passwordField.getPassword());
                String confirm = String.valueOf(confirmPasswordField.getPassword());

                // Validation
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "❌ Username and password cannot be empty!");
                    return;
                }

                if (!password.equals(confirm)) {
                    JOptionPane.showMessageDialog(null, "❌ Passwords do not match!");
                    return;
                }

                if (password.length() < 6) {
                    JOptionPane.showMessageDialog(null, "❌ Password must be at least 6 characters!");
                    return;
                }

                if (userDB.userExists(username)) {
                    JOptionPane.showMessageDialog(null, "❌ Username already exists!");
                    return;
                }

                // Add user
                if (userDB.addUser(username, password)) {
                    JOptionPane.showMessageDialog(null, "✅ Account created successfully! Please login.");
                    new LoginGUI(); // Go back to login
                    dispose(); // Close signup window
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Error creating account. Try again.");
                }
            }
        });

        // Back button action
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new LoginGUI();
                dispose();
            }
        });
    }
}