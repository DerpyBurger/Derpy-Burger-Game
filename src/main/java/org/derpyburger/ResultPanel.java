package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class ResultPanel extends JPanel {

    public ResultPanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));


        JLabel title = new JLabel("Final Results Are Upon Us!", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(200,20, 400, 30);
        add(title);

        JLabel score = new JLabel("You Have Scored:  points",  JLabel.CENTER);
        score.setFont(new Font("Arial", Font.BOLD, 24));
        score.setBounds(200,300, 400, 30);
        add(score);

        JLabel scorePercent = new JLabel("This is:  % of the possible score",  JLabel.CENTER);
        scorePercent.setFont(new Font("Arial", Font.BOLD, 24));
        scorePercent.setBounds(200,340, 400, 30);
        add(scorePercent);

        JLabel outcome = new JLabel("This makes you a: ",  JLabel.CENTER);
        outcome.setFont(new Font("Arial", Font.BOLD, 24));
        outcome.setBounds(200,380, 400, 30);
        add(outcome);

        JLabel burgerPic = new JLabel(new ImageIcon(getClass().getResource("/Images/burger.png")));
        burgerPic.setBounds(300,120,200,163);
        add(burgerPic);



        JButton revealScore = new JButton("Reveal My Score");
        revealScore.setFont(new Font("Arial", Font.BOLD, 18));
        revealScore.setBackground(new Color(0xFFF3E1));
        revealScore.addActionListener(e -> {
            score.setText("You Have Scored: " + gameState.points +  " points");
            scorePercent.setText("This is: " + gameState.scorePercent(gameState.points) + "% of possible score");
            if (gameState.points == 10) {
                outcome.setText("This makes you a: Derpy Chef");
            } else if (gameState.points <= 9 && gameState.points > 7) {
                outcome.setText("This makes you a: Chef");
            } else if (gameState.points <= 7) {
                outcome.setText("This makes you an: Assistant Chef");
            } else {
                outcome.setText("DEBUG");
            }
        });
        revealScore.setFocusPainted(false);
        revealScore.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        revealScore.setBounds(300,65, 200, 40);
        add(revealScore);

        JButton endGame = new JButton("End The Game");
        endGame.setFont(new Font("Arial", Font.BOLD, 18));
        endGame.setBackground(new Color(0xFFF3E1));
        endGame.addActionListener(e -> {
            System.exit(0);
        });
        endGame.setFocusPainted(false);
        endGame.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        endGame.setBounds(330,450, 150, 40);
        add(endGame);



    }}
