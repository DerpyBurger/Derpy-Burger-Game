package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class FlipPanel extends JPanel {

    public FlipPanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));

        JLabel title = new JLabel("Time to Flip our Burgers!!", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(200,20, 400, 30);
        add(title);

        JLabel subTitle = new JLabel("Press Flip to flip the Burger as many times as you want", SwingConstants.CENTER);
        subTitle.setFont(new Font("Arial", Font.BOLD, 12));
        subTitle.setBounds(200,50, 400, 30);
        add(subTitle);

        JLabel subTitle2 = new JLabel("Use the cheese button to add cheese and finish this stage", SwingConstants.CENTER);
        subTitle2.setFont(new Font("Arial", Font.BOLD, 12));
        subTitle2.setBounds(200,65, 400, 30);
        add(subTitle2);

        JLabel flipAmountLabel = new JLabel("Flip Amount: 0");
        flipAmountLabel.setFont(new Font("Arial", Font.BOLD, 24));
        flipAmountLabel.setBounds(300,90, 600, 30);
        add(flipAmountLabel);


        JButton flipButton = new JButton("Flip");
        flipButton.setFont(new Font("Arial", Font.BOLD, 14));
        flipButton.setBackground(new Color(0xFF6D6D));
        flipButton.addActionListener(e -> {
            if (flipButton.getText().equals("BURNT")) {
                frame.showPanel("Fail");
            }
            else if (gameState.flips[0] == 5) {
                flipButton.setText("BURNT");
                flipButton.setBackground(new Color(0xFF0000));
            } else {
                gameState.flips[0]++;
                flipAmountLabel.setText("Flip Amount: " + gameState.flips[0]);
            }
        });
        flipButton.setFocusPainted(false);
        flipButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        flipButton.setBounds(150,450, 200, 40);
        add(flipButton);

        JButton cheeseAndStopButton = new JButton("Cheese");
        cheeseAndStopButton.setFont(new Font("Arial", Font.BOLD, 14));
        cheeseAndStopButton.setBackground(new Color(0xFFCB00));
        cheeseAndStopButton.addActionListener(e -> {
            if (gameState.flips[0] == 0) {
                frame.showPanel("Fail");
                gameState.failReason = "Burger was UNDERCOOKED!";
            }
            else if(gameState.flips[0] == 1) {
                frame.showPanel("Toppings");
                gameState.points += 1;
            }
            else if(gameState.flips[0] == 2) {
                frame.showPanel("Toppings");
                gameState.points += 2;

            }
            else if(gameState.flips[0] <= 4) {
                frame.showPanel("Toppings");
                gameState.points += 1;
            }
            else {
                frame.showPanel("Fail");
                gameState.failReason = "Burger was OVERCOOKED!";
            }
        });
        cheeseAndStopButton.setFocusPainted(false);
        cheeseAndStopButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        cheeseAndStopButton.setBounds(450,450, 200, 40);
        add(cheeseAndStopButton);


        JLabel meatLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/pattyflipping.png")));
        meatLabel.setBounds(230,100,360,360);
        add(meatLabel);

    }
}