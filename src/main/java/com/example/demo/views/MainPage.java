package com.example.demo.views;

import javax.swing.*;
import java.awt.*;

public class MainPage extends JPanel {

    private JPanel mainPanel;
    private CardLayout cardLayout;

    public MainPage(JPanel mainPanel, CardLayout cardLayout) {
        this.mainPanel = mainPanel;
        this.cardLayout = cardLayout;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(3, 1));

        JButton accountButton = new JButton("Account");
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");

        add(accountButton);
        add(depositButton);
        add(withdrawButton);

        accountButton.addActionListener(e -> cardLayout.show(mainPanel, "account"));
        depositButton.addActionListener(e -> cardLayout.show(mainPanel, "deposit"));
        withdrawButton.addActionListener(e -> cardLayout.show(mainPanel, "withdraw"));
    }
}
