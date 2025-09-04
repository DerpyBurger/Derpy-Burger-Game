package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class FailPanel extends JPanel {

    public FailPanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xFF6C6C));


        JLabel title = new JLabel("YOU HAVE FAILED", JLabel.CENTER);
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

        JLabel failReasonPanel = new JLabel("Your Reason for Failing was: ",  JLabel.CENTER);
        failReasonPanel.setFont(new Font("Arial", Font.BOLD, 24));
        failReasonPanel.setBounds(50,380, 700, 30);
        add(failReasonPanel);

        JLabel burgerPic = new JLabel(new ImageIcon(getClass().getResource("/Images/burger.png")));
        burgerPic.setBounds(300,120,200,163);
        add(burgerPic);



        JButton revealScore = new JButton("Reveal My Score");
        revealScore.setFont(new Font("Arial", Font.BOLD, 18));
        revealScore.setBackground(new Color(0xFFF3E1));
        revealScore.addActionListener(e -> {
            score.setText("You Have Scored: " + gameState.points +  " points");
            scorePercent.setText("This is: " + gameState.scorePercent(gameState.points) + "% of possible score");
            failReasonPanel.setText("Your Reason for Failing was: " + gameState.failReason);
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
