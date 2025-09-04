package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {

    public StartPanel(GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));

        JLabel title = new JLabel("Welcome To Burger Game, To Begin, Click Start!");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(200,80, 700, 30);


        JButton startButton = new JButton("Start");
        startButton.setFont(new Font("Arial", Font.BOLD, 24));
        startButton.addActionListener(e -> frame.showPanel("Squash"));
        startButton.setBackground(new Color(0xFF7C00));
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        startButton.setBounds(300,300, 200, 200);


        JLabel logo1Label = new JLabel(new ImageIcon(getClass().getResource("/Images/logo1.jpg")));
        logo1Label.setBounds(0,0,160,160);

        add(title);
        add(startButton);
        add(logo1Label);
    }
}

