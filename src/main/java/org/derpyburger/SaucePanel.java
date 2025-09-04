package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class SaucePanel extends JPanel {

    public SaucePanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));

        JLabel title = new JLabel("Time to Sauce-it-up!!", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(210,20, 400, 30);
        add(title);

        JLabel subTitle = new JLabel("Type how many dollops of sauce should be on the Burger!", SwingConstants.CENTER);
        subTitle.setFont(new Font("Arial", Font.BOLD, 12));
        subTitle.setBounds(200,50, 400, 30);
        add(subTitle);

        JTextField sauceDollopTextField = new JTextField("", SwingConstants.CENTER);
        sauceDollopTextField.setFont(new Font("Arial", Font.BOLD, 26));
        sauceDollopTextField.setBackground(new Color(0xFF6D6D));
        sauceDollopTextField.setHorizontalAlignment(JTextField.CENTER);
        sauceDollopTextField.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        sauceDollopTextField.setBounds(300,350, 200, 80);
        add(sauceDollopTextField);

        JButton enterSauce = new JButton("Confirm Amount");
        enterSauce.setFont(new Font("Arial", Font.BOLD, 14));
        enterSauce.addActionListener(e -> {
            if (sauceDollopTextField.getText().equals("0")) {
                gameState.sauceBlobs = 0;
                frame.showPanel("Fail");
                gameState.failReason = "No SAUCE!";
            } else if (sauceDollopTextField.getText().equals("1")) {
                gameState.sauceBlobs = 1;
                gameState.points += 1;
                frame.showPanel("Result");
                System.out.println(gameState.points);
            } else if (sauceDollopTextField.getText().equals("2")) {
                gameState.sauceBlobs = 2;
                gameState.points += 3;
                frame.showPanel("Result");
                System.out.println(gameState.points);
            } else if (sauceDollopTextField.getText().equals("3")) {
                gameState.sauceBlobs = 3;
                gameState.points += 2;
                frame.showPanel("Result");
                System.out.println(gameState.points);
            } else if (sauceDollopTextField.getText().equals("4")) {
                gameState.sauceBlobs = 4;
                gameState.points += 1;
                frame.showPanel("Result");
                System.out.println(gameState.points);
            } else {
                int sauceBlobsHere = Integer.parseInt(sauceDollopTextField.getText());
                gameState.sauceBlobs = sauceBlobsHere;
                if (sauceBlobsHere <= 15) {
                    frame.showPanel("Result");
                } else {
                    frame.showPanel("Fail");
                    gameState.failReason = "TOO Much Sauce!";
                }
            }

        });
        enterSauce.setBackground(new Color(0xFF6D6D));
        enterSauce.setBounds(300,450, 200, 40);
        enterSauce.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        add(enterSauce);


        JLabel meatLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/sauce.png")));
        meatLabel.setBounds(340,90,119,260);
        add(meatLabel);
    }}
