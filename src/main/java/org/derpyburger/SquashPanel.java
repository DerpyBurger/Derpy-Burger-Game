package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class SquashPanel extends JPanel {

    public SquashPanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));

        JLabel title = new JLabel("Time to Squash our Burgers!!");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(240,20, 400, 30);
        add(title);

        JLabel subTitle = new JLabel("Squash the meat into 3 patties to continue");
        subTitle.setFont(new Font("Arial", Font.BOLD, 12));
        subTitle.setBounds(280,50, 250, 30);
        add(subTitle);

        JLabel squashAmount = new JLabel("Squash Amount: 0");
        squashAmount.setFont(new Font("Arial", Font.BOLD, 24));
        squashAmount.setBounds(300,80, 600, 30);
        add(squashAmount);


        JButton squashButton = new JButton("Squash");
        squashButton.setFont(new Font("Arial", Font.BOLD, 14));
        squashButton.setBackground(new Color(0xFF6D6D));
        squashButton.addActionListener(e -> {
            if (squashButton.getText().equalsIgnoreCase("Continue")) {
                frame.showPanel("Seasoning");
                gameState.pattySquashed = true;
                gameState.points += 1;
                System.out.println(gameState.points);
            }
            else if (gameState.pattySquashes[0] < 2) {
                gameState.pattySquashes[0]++;
                squashAmount.setText("Squash Amount: " + gameState.pattySquashes[0]);
            }
            else if (gameState.pattySquashes[0] <= 3 && gameState.pattySquashes[0] > 1 ) {
                gameState.pattySquashes[0]++;
                squashAmount.setText("Squash Amount: " + gameState.pattySquashes[0]);
                squashButton.setText("Continue");
                squashButton.setBackground(new Color(0xC0FF40));
            }
        });
        squashButton.setFocusPainted(false);
        squashButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        squashButton.setBounds(300,450, 200, 40);
        add(squashButton);


        JLabel meatLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/mincemeat.png")));
        meatLabel.setBounds(160,100,471,360);
        add(meatLabel);

    }
}