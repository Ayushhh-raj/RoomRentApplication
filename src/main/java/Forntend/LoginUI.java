package Forntend;

import Backend.service.AuthService;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    private static final long serialVersionUID = 1L;

    public LoginUI() {

        setTitle("RoomRent App - Login");
        setSize(420,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230, 240, 250));
        setLayout(new GridBagLayout());

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(320,260));
        panel.setBackground(Color.WHITE);
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("RoomRent Login", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(30, 60, 120));

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton forgotBtn = new JButton("Forgot Password");

        loginBtn.setBackground(new Color(40, 120, 200));
        loginBtn.setForeground(Color.WHITE);

        AuthService auth = new AuthService();

        // Title
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        // Username
        gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        panel.add(username, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        panel.add(password, gbc);

        // Login Button
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        // Register Button
        gbc.gridy = 4;
        panel.add(registerBtn, gbc);

        // Forgot Button
        gbc.gridy = 5;
        panel.add(forgotBtn, gbc);

        add(panel);

        // ===================== ACTIONS ===================== //

        // Login
        loginBtn.addActionListener(e -> {

            if(username.getText().isEmpty() ||
                    password.getPassword().length == 0) {

                JOptionPane.showMessageDialog(this,
                        "Please enter username and password!");
                return;
            }

            boolean success = auth.login(
                    username.getText(),
                    new String(password.getPassword())
            );

            if(success) {
                JOptionPane.showMessageDialog(this,
                        "Login Successful!");
                new DashboardUI();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");
            }
        });

        // Register
        registerBtn.addActionListener(e -> {

            if(username.getText().isEmpty() ||
                    password.getPassword().length == 0) {

                JOptionPane.showMessageDialog(this,
                        "Please enter username and password!");
                return;
            }

            boolean success = auth.register(
                    username.getText(),
                    new String(password.getPassword())
            );

            if(success)
                JOptionPane.showMessageDialog(this,
                        "User Registered Successfully!");
            else
                JOptionPane.showMessageDialog(this,
                        "User already exists!");
        });

        // Forgot Password
        forgotBtn.addActionListener(e -> {

            if(username.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Enter username first!");
                return;
            }

            String newPass = JOptionPane.showInputDialog(
                    this,
                    "Enter New Password:"
            );

            if(newPass != null && !newPass.isEmpty()) {

                boolean updated = auth.forgotPassword(
                        username.getText(),
                        newPass
                );

                if(updated)
                    JOptionPane.showMessageDialog(this,
                            "Password Updated Successfully!");
                else
                    JOptionPane.showMessageDialog(this,
                            "User Not Found!");
            }
        });

        setVisible(true);
    }
}
