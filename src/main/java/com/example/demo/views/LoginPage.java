package com.example.demo.views;

import com.example.demo.models.DAOs.UserDAOs;
import com.example.demo.models.connection.UserConnection;
import com.example.demo.models.entities.User;
import com.example.demo.util.Global;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;

public class LoginPage extends JPanel {

    private JTextField cpfTextField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createAccountButton;
    private JLabel cpfErrorLabel;
    private JLabel passwordErrorLabel;

    private JPanel mainPanel;
    private CardLayout cardLayout;

    public LoginPage(JPanel mainPanel, CardLayout cardLayout) {
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // CPF Label and TextField
        JLabel cpfLabel = new JLabel("CPF:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(cpfLabel, gbc);

        cpfTextField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(cpfTextField, gbc);

        cpfErrorLabel = new JLabel();
        cpfErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        gbc.gridy = 0;
        add(cpfErrorLabel, gbc);

        // Password Label and Field
        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(passwordLabel, gbc);

        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(passwordField, gbc);

        passwordErrorLabel = new JLabel();
        passwordErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        gbc.gridy = 1;
        add(passwordErrorLabel, gbc);

        // Login Button
        loginButton = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(loginButton, gbc);

        // Create Account Button
        createAccountButton = new JButton("Create Account");
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(createAccountButton, gbc);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    handleLogin();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    showError(cpfErrorLabel, "Database error.");
                }
            }
        });

        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "createAccount");
            }
        });
    }

    private void handleLogin() throws SQLException {
        String cpf = cpfTextField.getText();
        String password = new String(passwordField.getPassword());

        if (validateCpfField(cpfTextField, cpfErrorLabel) && validatePasswordField(passwordField, passwordErrorLabel)) {
            try {
                Connection userDBConnection = new UserConnection().conectar();
                UserDAOs userDAOs = new UserDAOs();
                User user = userDAOs.getUserByCpf(userDBConnection, cpf);

                if (user == null || !user.getPassword().equals(password)) {
                    showError(cpfErrorLabel, "Invalid CPF or password.");
                    showError(passwordErrorLabel, "Invalid CPF or password.");
                    return;
                }

                Global.setLoggedInUser(cpf);
                cardLayout.show(mainPanel, "main");

            } catch (SQLException e) {
                showError(cpfErrorLabel, "Error connecting to the database.");
                e.printStackTrace();
            }
        }
    }

    private boolean validateCpfField(JTextField field, JLabel errorLabel) throws SQLException {
        if (validateNullField(field, errorLabel, "CPF is required.")) {
            String cpf = field.getText().trim();
            if (!cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
                showError(errorLabel, "Invalid CPF format (XXX.XXX.XXX-XX).");
                return false;
            }

            Connection userDbConnection = null;
            try {
                userDbConnection = new UserConnection().conectar();
                UserDAOs userDAOs = new UserDAOs();

                if (userDAOs.getUserByCpf(userDbConnection, cpf) != null) {
                    hideError(errorLabel);
                    return true;
                } else {
                    showError(errorLabel, "CPF not registered.");
                    return false;
                }
            } finally {
                if (userDbConnection != null) {
                    try {
                        userDbConnection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return false;
    }

    private boolean validatePasswordField(JPasswordField field, JLabel errorLabel) {
        if (validateNullField(field, errorLabel, "Password is required.")) {
            String password = new String(field.getPassword()).trim();
            if (password.length() < 6) {
                showError(errorLabel, "Password must have at least 6 characters.");
                return false;
            } else {
                hideError(errorLabel);
                return true;
            }
        }
        return false;
    }

    private boolean validateNullField(JPasswordField field, JLabel errorLabel, String errorMessage) {
        if (field.getPassword().length == 0) {
            showError(errorLabel, errorMessage);
            return false;
        } else {
            hideError(errorLabel);
            return true;
        }
    }

    private boolean validateNullField(JTextField field, JLabel errorLabel, String errorMessage) {
        if (field.getText() == null || field.getText().trim().isEmpty()) {
            showError(errorLabel, errorMessage);
            return false;
        } else {
            hideError(errorLabel);
            return true;
        }
    }

    private void showError(JLabel errorLabel, String message) {
        if (errorLabel != null) {
            errorLabel.setText(message);
        }
    }

    private void hideError(JLabel errorLabel) {
        if (errorLabel != null) {
            errorLabel.setText("");
        }
    }
}
