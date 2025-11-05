package com.example.demo.views;

import com.example.demo.models.DAOs.UserDAOs;
import com.example.demo.models.connection.UserConnection;
import com.example.demo.models.entities.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.text.MaskFormatter;

public class CreateAccountPage extends JPanel {

    private JTextField nameField;
    private JTextField emailField;
    private JFormattedTextField birthDateField;
    private JFormattedTextField cpfField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private JLabel nameErrorLabel;
    private JLabel emailErrorLabel;
    private JLabel birthDateErrorLabel;
    private JLabel cpfErrorLabel;
    private JLabel passwordErrorLabel;
    private JLabel confirmPasswordErrorLabel;

    private JPanel mainPanel;
    private CardLayout cardLayout;

    public CreateAccountPage(JPanel mainPanel, CardLayout cardLayout) {
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Full Name:"), gbc);
        nameField = new JTextField(20);
        gbc.gridx = 1;
        add(nameField, gbc);
        nameErrorLabel = new JLabel();
        nameErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(nameErrorLabel, gbc);

        // Email
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("Email:"), gbc);
        emailField = new JTextField(20);
        gbc.gridx = 1;
        add(emailField, gbc);
        emailErrorLabel = new JLabel();
        emailErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(emailErrorLabel, gbc);

        // Birth Date
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("Birth Date (DD/MM/YYYY):"), gbc);
        try {
            MaskFormatter birthDateFormatter = new MaskFormatter("##/##/####");
            birthDateField = new JFormattedTextField(birthDateFormatter);
            birthDateField.setColumns(20);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        gbc.gridx = 1;
        add(birthDateField, gbc);
        birthDateErrorLabel = new JLabel();
        birthDateErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(birthDateErrorLabel, gbc);

        // CPF
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("CPF (XXX.XXX.XXX-XX):"), gbc);
        try {
            MaskFormatter cpfFormatter = new MaskFormatter("###.###.###-##");
            cpfField = new JFormattedTextField(cpfFormatter);
            cpfField.setColumns(20);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        gbc.gridx = 1;
        add(cpfField, gbc);
        cpfErrorLabel = new JLabel();
        cpfErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(cpfErrorLabel, gbc);

        // Password
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        add(passwordField, gbc);
        passwordErrorLabel = new JLabel();
        passwordErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(passwordErrorLabel, gbc);

        // Confirm Password
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("Confirm Password:"), gbc);
        confirmPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        add(confirmPasswordField, gbc);
        confirmPasswordErrorLabel = new JLabel();
        confirmPasswordErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(confirmPasswordErrorLabel, gbc);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton submitButton = new JButton("Create Account");
        JButton backButton = new JButton("Back");
        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);

        gbc.gridy++;
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(buttonPanel, gbc);

        submitButton.addActionListener(e -> {
            try {
                validateAndProceed();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        backButton.addActionListener(e -> cardLayout.show(mainPanel, "login"));
    }

    private void validateAndProceed() throws SQLException {
        boolean allFieldsValid = true;

        allFieldsValid &= validateNameField(nameField, nameErrorLabel);
        allFieldsValid &= validateEmailField(emailField, emailErrorLabel);
        allFieldsValid &= validateBirthDateField(birthDateField, birthDateErrorLabel);
        allFieldsValid &= validateCpfField(cpfField, cpfErrorLabel);
        allFieldsValid &= validatePasswordField(passwordField, passwordErrorLabel);
        allFieldsValid &= validateConfirmPasswordField(confirmPasswordField, confirmPasswordErrorLabel);

        if (allFieldsValid) {
            // All fields are valid
            System.out.println("Form is valid. Proceeding with account creation...");

            Connection userDbConnection = new UserConnection().conectar();
            UserDAOs userDAOs = new UserDAOs();

            User userToCreate = new User(
                nameField.getText().trim(),
                emailField.getText().trim(),
                cpfField.getText().trim(),
                new String(passwordField.getPassword()).trim(),
                0.0f, // Default balance
                java.sql.Date.valueOf(LocalDate.parse(birthDateField.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")))
            );

            try {
                User createdUser = userDAOs.createUser(userDbConnection, userToCreate);
                if (createdUser != null) {
                    System.out.println("User created successfully: " + createdUser);
                    // Navigate to main page
                } else {
                    System.out.println("Failed to create user.");
                }
            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Error creating user: " + e.getMessage());
            }
        } else {
            System.out.println("Form is invalid. Please correct the errors.");
        }
    }

    private boolean validateNameField(JTextField field, JLabel errorLabel) {
        // Validation logic from controller
        return true;
    }

    private boolean validateEmailField(JTextField field, JLabel errorLabel) {
        // Validation logic from controller
        return true;
    }

    private boolean validateBirthDateField(JFormattedTextField field, JLabel errorLabel) {
        // Validation logic from controller
        return true;
    }

    private boolean validateCpfField(JFormattedTextField field, JLabel errorLabel) {
        // Validation logic from controller
        return true;
    }

    private boolean validatePasswordField(JPasswordField field, JLabel errorLabel) {
        // Validation logic from controller
        return true;
    }

    private boolean validateConfirmPasswordField(JPasswordField field, JLabel errorLabel) {
        // Validation logic from controller
        return true;
    }
}
