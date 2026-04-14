package ui;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterUI {

    public RegisterUI() {

        JFrame frame = new JFrame("Register");

        // 🔹 MAIN PANEL (CENTERED)
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔹 NAME
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        JTextField nameField = new JTextField(15);
        panel.add(nameField, gbc);

        // 🔹 EMAIL
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField emailField = new JTextField(15);
        panel.add(emailField, gbc);

        // 🔹 PASSWORD
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField passField = new JPasswordField(15);
        panel.add(passField, gbc);

        // 🔹 BUTTON
        gbc.gridx = 0;
        gbc.gridy = 3;
        JButton registerBtn = new JButton("Register");
        panel.add(registerBtn, gbc);

        gbc.gridx = 1;
        JButton backBtn = new JButton("Back");
        panel.add(backBtn, gbc);

        frame.add(panel);

        // 🔹 FRAME SETTINGS
        frame.setSize(500, 350);
        frame.setLocationRelativeTo(null); // center screen
        frame.setVisible(true);

        // 🔹 BUTTON LOGIC (same as yours)
        registerBtn.addActionListener(e -> {

            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passField.getPassword());

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields are required");
                return;
            }

            if (!email.contains("@") || email.length() < 5) {
                JOptionPane.showMessageDialog(frame, "Invalid Email");
                return;
            }

            UserDAO dao = new UserDAO();

            if (dao.isUserExists(email)) {
                JOptionPane.showMessageDialog(frame, "User already exists");
                return;
            }

            if (dao.register(name, email, password)) {
                JOptionPane.showMessageDialog(frame, "Registration Successful");

                frame.dispose();
                new LoginUI();

            } else {
                JOptionPane.showMessageDialog(frame, "Registration Failed");
            }
        });

        // 🔹 BACK BUTTON (NEW UX IMPROVEMENT)
        backBtn.addActionListener(e -> {
            frame.dispose();
            new LoginUI();
        });
    }

    public static void main(String[] args) {
        new RegisterUI();
    }
}