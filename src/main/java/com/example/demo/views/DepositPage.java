package com.example.demo.views;

import com.example.demo.models.DAOs.UserDAOs;
import com.example.demo.models.connection.UserConnection;
import com.example.demo.models.entities.User;
import com.example.demo.util.Global;
import com.example.demo.util.PaymentEnum;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class DepositPage extends JPanel {

    private JPanel mainPanel;
    private CardLayout cardLayout;

    private JLabel currentBalanceLabel;
    private JTextField amountField;
    private JComboBox<String> paymentMethodCombo;
    private JLabel amountErrorLabel;
    private JLabel paymentMethodErrorLabel;

    public DepositPage(JPanel mainPanel, CardLayout cardLayout) {
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Current Balance
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Current Balance:"), gbc);
        currentBalanceLabel = new JLabel();
        gbc.gridx = 1;
        add(currentBalanceLabel, gbc);

        // Amount
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("Amount:"), gbc);
        amountField = new JTextField(20);
        gbc.gridx = 1;
        add(amountField, gbc);
        amountErrorLabel = new JLabel();
        amountErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(amountErrorLabel, gbc);

        // Payment Method
        gbc.gridy++;
        gbc.gridx = 0;
        add(new JLabel("Payment Method:"), gbc);
        paymentMethodCombo = new JComboBox<>();
        for (PaymentEnum.PaymentType paymentType : PaymentEnum.PaymentType.values()) {
            paymentMethodCombo.addItem(paymentType.getDescription());
        }
        gbc.gridx = 1;
        add(paymentMethodCombo, gbc);
        paymentMethodErrorLabel = new JLabel();
        paymentMethodErrorLabel.setForeground(Color.RED);
        gbc.gridx = 2;
        add(paymentMethodErrorLabel, gbc);

        // Quick Amount Buttons
        gbc.gridy++;
        gbc.gridx = 1;
        JPanel quickAmountPanel = new JPanel(new FlowLayout());
        JButton quick50 = new JButton("+50");
        JButton quick100 = new JButton("+100");
        JButton quick200 = new JButton("+200");
        JButton quick500 = new JButton("+500");
        quickAmountPanel.add(quick50);
        quickAmountPanel.add(quick100);
        quickAmountPanel.add(quick200);
        quickAmountPanel.add(quick500);
        add(quickAmountPanel, gbc);


        // Confirm and Back Buttons
        gbc.gridy++;
        gbc.gridx = 1;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton confirmButton = new JButton("Confirm");
        JButton backButton = new JButton("Back");
        buttonPanel.add(confirmButton);
        buttonPanel.add(backButton);
        add(buttonPanel, gbc);


        // Action Listeners
        confirmButton.addActionListener(e -> {
            try {
                handleConfirmDeposit();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "main"));
        quick50.addActionListener(e -> setQuickAmount(50));
        quick100.addActionListener(e -> setQuickAmount(100));
        quick200.addActionListener(e -> setQuickAmount(200));
        quick500.addActionListener(e -> setQuickAmount(500));

        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                try {
                    loadUserData();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void loadUserData() throws SQLException {
        User loggedUser = Global.getLoggedInUser();
        if (loggedUser != null) {
            currentBalanceLabel.setText(
                NumberFormat.getCurrencyInstance(Locale.of("pt", "BR")).format(loggedUser.getSaldo())
            );
        }
    }

    private void handleConfirmDeposit() throws SQLException {
        boolean allFieldsValid = true;

        allFieldsValid &= validateSaldo(amountField, amountErrorLabel);
        allFieldsValid &= validatePaymentMethod((String) paymentMethodCombo.getSelectedItem(), paymentMethodErrorLabel);

        if (allFieldsValid) {
            String amountText = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR")).format(
                Double.parseDouble(amountField.getText())
            );

            System.out.println("Proceeding with deposit of: " + amountText + " via " + paymentMethodCombo.getSelectedItem());

            Connection userDbConnection = new UserConnection().conectar();
            UserDAOs userDAOs = new UserDAOs();

            User updated_user = userDAOs.incrementUserSaldo(
                userDbConnection,
                Global.getLoggedInUser(),
                Double.parseDouble(amountField.getText())
            );

            if (updated_user != null) {
                Global.setLoggedInUser(updated_user.getCpf());
                loadUserData();
            } else {
                System.out.println("Error updating user balance.");
            }
        }
    }

    private boolean validateSaldo(JTextField field, JLabel errorLabel) {
        // Validation logic
        return true;
    }

    private boolean validatePaymentMethod(String paymentMethod, JLabel errorLabel) {
        // Validation logic
        return true;
    }

    private void setQuickAmount(double amount) {
        double currentAmount = 0;
        try {
            currentAmount = Double.parseDouble(amountField.getText());
        } catch (NumberFormatException e) {
            // Ignore, current amount is 0
        }
        amountField.setText(String.valueOf(currentAmount + amount));
    }
}
