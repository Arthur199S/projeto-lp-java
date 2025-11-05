package com.example.demo.views;

import com.example.demo.models.entities.User;
import com.example.demo.util.Global;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class AccountDisplayPage extends JPanel {

    private JPanel mainPanel;
    private CardLayout cardLayout;

    private JLabel nameLabel;
    private JLabel cpfLabel;
    private JLabel emailLabel;
    private JLabel birthDateLabel;
    private JLabel balanceLabel;

    public AccountDisplayPage(JPanel mainPanel, CardLayout cardLayout) {
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Name:"));
        nameLabel = new JLabel();
        add(nameLabel);

        add(new JLabel("CPF:"));
        cpfLabel = new JLabel();
        add(cpfLabel);

        add(new JLabel("Email:"));
        emailLabel = new JLabel();
        add(emailLabel);

        add(new JLabel("Birth Date:"));
        birthDateLabel = new JLabel();
        add(birthDateLabel);

        add(new JLabel("Balance:"));
        balanceLabel = new JLabel();
        add(balanceLabel);

        JButton backButton = new JButton("Back");
        add(new JLabel()); // Placeholder
        add(backButton);

        backButton.addActionListener(e -> cardLayout.show(mainPanel, "main"));

        // This method will be called to populate the labels with user data
        // when the panel is shown.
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
            nameLabel.setText(loggedUser.getNome());
            cpfLabel.setText(loggedUser.getCpf());
            emailLabel.setText(loggedUser.getEmail());
            birthDateLabel.setText(loggedUser.getNascimento().toString());
            balanceLabel.setText(String.valueOf(loggedUser.getSaldo()));
        }
    }
}
