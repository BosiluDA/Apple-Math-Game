package com.apple.game.peripherals;

import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.awt.Font;
import java.awt.Color;

public class LoginGUI extends JFrame {

    private static final long serialVersionUID = -6921462126880570161L;
    private static final String COOKIE_FILE = "cookie.txt";

    public static void main(String[] args) {
        new LoginGUI();
    }

    private JButton blogin = new JButton("Login");
    private JButton bsignup = new JButton("Sign Up");
    private JPanel panel = new JPanel();
    private JTextField txuser = new JTextField(15);
    private JPasswordField pass = new JPasswordField(15);
    private JCheckBox rememberMe = new JCheckBox("Remember Me");

    private LoginData ldata = new LoginData();

    public LoginGUI() {
        super("🍎 Apple Math Game - Login");
        setSize(400, 300);
        setLocation(500, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel.setLayout(null);
        panel.setBackground(new Color(255, 255, 200));

        JLabel titleLabel = new JLabel("🍎 APPLE MATH GAME 🍎");
        titleLabel.setBounds(80, 10, 250, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 60, 80, 20);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(userLabel);

        txuser.setBounds(140, 60, 180, 25);
        panel.add(txuser);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 80, 20);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(passLabel);

        pass.setBounds(140, 100, 180, 25);
        panel.add(pass);

        rememberMe.setBounds(140, 135, 120, 20);
        rememberMe.setBackground(new Color(255, 255, 200));
        panel.add(rememberMe);

        blogin.setBounds(90, 170, 90, 30);
        blogin.setBackground(new Color(200, 255, 200));
        blogin.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(blogin);

        bsignup.setBounds(200, 170, 90, 30);
        bsignup.setBackground(new Color(200, 200, 255));
        bsignup.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(bsignup);

        getContentPane().add(panel);

        // Load saved cookie if exists
        loadCookie();

        setVisible(true);
        setupActions();
    }

    private void setupActions() {
        blogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String username = txuser.getText().trim();
                String password = String.valueOf(pass.getPassword());

                if (ldata.checkPassword(username, password)) {
                    // Save cookie if remember me is checked
                    if (rememberMe.isSelected()) {
                        saveCookie(username);
                    } else {
                        // Delete cookie if exists
                        new File(COOKIE_FILE).delete();
                    }

                    JOptionPane.showMessageDialog(null, "🍎 Welcome " + username + "!");
                    GameGUI theGame = new GameGUI(username);
                    theGame.setVisible(true);
                    dispose(); // Close login window
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Wrong Password/Username");
                    txuser.setText("");
                    pass.setText("");
                    txuser.requestFocus();
                }
            }
        });

        bsignup.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new SignupGUI();
                dispose(); // Close login window
            }
        });
    }

    private void saveCookie(String username) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(COOKIE_FILE))) {
            writer.println(username);
        } catch (IOException e) {
            System.out.println("Error saving cookie: " + e.getMessage());
        }
    }

    private void loadCookie() {
        File cookie = new File(COOKIE_FILE);
        if (cookie.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(cookie))) {
                String username = reader.readLine();
                if (username != null && !username.isEmpty()) {
                    txuser.setText(username);
                    pass.requestFocus();
                    JOptionPane.showMessageDialog(null, "🍎 Welcome back " + username + "!");
                }
            } catch (IOException e) {
                System.out.println("Error loading cookie: " + e.getMessage());
            }
        }
    }
}