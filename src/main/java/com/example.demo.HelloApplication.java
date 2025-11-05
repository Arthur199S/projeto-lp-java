package com.example.demo;

import com.example.demo.views.*;

import javax.swing.*;
import java.awt.*;

public class HelloApplication {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Banco CVETTI");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            CardLayout cardLayout = new CardLayout();
            JPanel mainPanel = new JPanel(cardLayout);

            LoginPage loginPage = new LoginPage(mainPanel, cardLayout);
            CreateAccountPage createAccountPage = new CreateAccountPage(mainPanel, cardLayout);
            MainPage mainPage = new MainPage(mainPanel, cardLayout);
            AccountDisplayPage accountDisplayPage = new AccountDisplayPage(mainPanel, cardLayout);
            DepositPage depositPage = new DepositPage(mainPanel, cardLayout);

            // Placeholder panels
            JPanel withdrawPage = new JPanel();
            withdrawPage.add(new JLabel("Withdraw Page"));


            mainPanel.add(loginPage, "login");
            mainPanel.add(createAccountPage, "createAccount");
            mainPanel.add(mainPage, "main");
            mainPanel.add(accountDisplayPage, "account");
            mainPanel.add(depositPage, "deposit");
            mainPanel.add(withdrawPage, "withdraw");

            frame.add(mainPanel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
