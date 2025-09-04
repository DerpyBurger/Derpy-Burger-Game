package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class SeasoningPanel extends JPanel {

    public SeasoningPanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));

        JLabel title = new JLabel("Let's add some Seasoning");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(240,20, 400, 30);
        add(title);

        JLabel subTitle = new JLabel("Choose Carefully!");
        subTitle.setFont(new Font("Arial", Font.BOLD, 12));
        subTitle.setBounds(340,50, 250, 30);
        add(subTitle);


        JButton saltButton = new JButton("Salt");
        saltButton.setFont(new Font("Arial", Font.BOLD, 14));
        saltButton.setBackground(new Color(0xFFF3E1));
        saltButton.addActionListener(e -> {
            frame.showPanel("Flip");
            gameState.seasoning = "Salt";
            gameState.points += 1;
            System.out.println(gameState.points);
            System.out.println(gameState.seasoning);

        });
        saltButton.setFocusPainted(false);
        saltButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        saltButton.setBounds(20,450, 150, 40);
        add(saltButton);

        JButton pepperButton = new JButton("Pepper");
        pepperButton.setFont(new Font("Arial", Font.BOLD, 14));
        pepperButton.setBackground(new Color(0xFF8F7C5D, true));
        pepperButton.addActionListener(e -> {
            frame.showPanel("Flip");
            gameState.seasoning = "Pepper";
            gameState.points += 1;
            System.out.println(gameState.points);
            System.out.println(gameState.seasoning);


        });
        pepperButton.setFocusPainted(false);
        pepperButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        pepperButton.setBounds(200,450, 150, 40);
        add(pepperButton);

        JButton saltAndPepperButton = new JButton("Salt & Pepper");
        saltAndPepperButton.setFont(new Font("Arial", Font.BOLD, 14));
        saltAndPepperButton.setBackground(new Color(0xE4CCB5));
        saltAndPepperButton.addActionListener(e -> {
            frame.showPanel("Flip");
            gameState.seasoning = "Salt & Pepper";
            gameState.points += 2;
            System.out.println(gameState.points);
            System.out.println(gameState.seasoning);

        });
        saltAndPepperButton.setFocusPainted(false);
        saltAndPepperButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        saltAndPepperButton.setBounds(390,450, 150, 40);
        add(saltAndPepperButton);

        JButton noSeasoningButton = new JButton("No Seasoning");
        noSeasoningButton.setFont(new Font("Arial", Font.BOLD, 14));
        noSeasoningButton.setBackground(new Color(0xFF7171));
        noSeasoningButton.addActionListener(e -> {
            frame.showPanel("Fail");
            gameState.seasoning = "No Seasoning";
            gameState.failReason = "You did NOT season!";
            System.out.println(gameState.failReason);

        });
        noSeasoningButton.setFocusPainted(false);
        noSeasoningButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        noSeasoningButton.setBounds(600,450, 150, 40);
        add(noSeasoningButton);


        JLabel saltImage = new JLabel(new ImageIcon(getClass().getResource("/Images/Salt.png")));
        saltImage.setBounds(0,100,200,360);
        add(saltImage);

        JLabel pepperImage = new JLabel(new ImageIcon(getClass().getResource("/Images/Pepper.png")));
        pepperImage.setBounds(170,100,200,360);
        add(pepperImage);

        JLabel saltAndPepperImage = new JLabel(new ImageIcon(getClass().getResource("/Images/Salt & pepper.png")));
        saltAndPepperImage.setBounds(350,100,200,360);
        add(saltAndPepperImage);

        JLabel noSeasoning = new JLabel(new ImageIcon(getClass().getResource("/Images/noseasoning.png")));
        noSeasoning.setBounds(570,100,200,360);
        add(noSeasoning);
        add(title);
    }
}
