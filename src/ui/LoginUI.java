package ui;

import dao.UserDAO;
import javax.swing.*;
import java.awt.*;

public class LoginUI {

    public LoginUI() {

        JFrame frame = new JFrame("Login");

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔹 EMAIL
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField email = new JTextField(15);
        panel.add(email, gbc);

        // 🔹 PASSWORD
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField password = new JPasswordField(15);
        panel.add(password, gbc);

        // 🔹 BUTTONS
        gbc.gridx = 0;
        gbc.gridy = 2;
        JButton loginBtn = new JButton("Login");
        panel.add(loginBtn, gbc);

        gbc.gridx = 1;
        JButton registerBtn = new JButton("Register");
        panel.add(registerBtn, gbc);

        frame.add(panel);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // 🔥 UPDATED LOGIN LOGIC (IMPORTANT CHANGE)
        loginBtn.addActionListener(e -> {
            UserDAO dao = new UserDAO();

            String emailText = email.getText().trim();
            String passText = new String(password.getPassword());

            if (emailText.isEmpty() || passText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields are required");
                return;
            }

            if (!emailText.contains("@")) {
                JOptionPane.showMessageDialog(frame, "Invalid Email");
                return;
            }

            // 🔥 GET USER ID (NOT BOOLEAN)
            int userId = dao.login(emailText, passText);

            if (userId != -1) {
                JOptionPane.showMessageDialog(frame, "Login Success");

                frame.dispose();

                // 🔥 PASS USER ID TO DASHBOARD
                new DashboardUI(userId);

            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Credentials");
            }
        });

        registerBtn.addActionListener(e -> {
            frame.dispose();
            new RegisterUI();
        });
    }

    public static void main(String[] args) {
        new LoginUI();
    }
}