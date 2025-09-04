package org.derpyburger;

import javax.swing.*;
import java.awt.*;

public class ToppingPanel extends JPanel {

    public ToppingPanel (GameFrame frame, GameState gameState) {
        setLayout(null);
        setBackground(new Color(0xffbe57));

        JLabel title = new JLabel("You Have Some Decisions To Make");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(200,20, 600, 30);
        add(title);

        JLabel subTitle = new JLabel("Select from the choices provided", SwingConstants.CENTER);
        subTitle.setFont(new Font("Arial", Font.BOLD, 12));
        subTitle.setBounds(200,50, 400, 30);
        add(subTitle);

        JLabel orLabel1 = new JLabel("OR", SwingConstants.CENTER);
        orLabel1.setFont(new Font("Arial", Font.BOLD, 30));
        orLabel1.setBounds(200,255, 400, 30);
        add(orLabel1);

        JLabel orLabel2 = new JLabel("OR", SwingConstants.CENTER);
        orLabel2.setFont(new Font("Arial", Font.BOLD, 30));
        orLabel2.setBounds(200,455, 400, 30);
        add(orLabel2);

        JButton sesameSeedButton = new JButton("Sesame Seeds");
        sesameSeedButton.setFont(new Font("Arial", Font.BOLD, 14));

        JButton noSesameSeedButton = new JButton("Plain Bun");
        noSesameSeedButton.setFont(new Font("Arial", Font.BOLD, 14));

        sesameSeedButton.setBackground(new Color(0xFF6D6D));
        sesameSeedButton.addActionListener(e -> {
            gameState.sesameSeeds = true;
            gameState.points += 1;
            noSesameSeedButton.setBackground(new Color(0x000000));
            // remove(noSesameSeedButton);
        });
        sesameSeedButton.setFocusPainted(false);
        sesameSeedButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        sesameSeedButton.setBounds(150,250, 200, 40);
        add(sesameSeedButton);

        noSesameSeedButton.setBackground(new Color(0xFFCB00));
        noSesameSeedButton.addActionListener(e -> {
            gameState.sesameSeeds = false;
            sesameSeedButton.setBackground(new Color(0x000000));
            //remove(sesameSeedButton);
        });
        noSesameSeedButton.setFocusPainted(false);
        noSesameSeedButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        noSesameSeedButton.setBounds(450,250, 200, 40);
        add(noSesameSeedButton);

        JButton baconButton = new JButton("Bacon");
        baconButton.setFont(new Font("Arial", Font.BOLD, 14));

        JButton noBaconButton = new JButton("No Bacon");
        noBaconButton.setFont(new Font("Arial", Font.BOLD, 14));

        baconButton.setBackground(new Color(0xFF6D6D));
        baconButton.addActionListener(e -> {
            gameState.hasBacon = true;
            noBaconButton.setBackground(new Color(0x000000));
            //remove(noBaconButton);

        });
        baconButton.setFocusPainted(false);
        baconButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        baconButton.setBounds(150,450, 200, 40);
        add(baconButton);

        noBaconButton.setBackground(new Color(0xFFCB00));
        noBaconButton.addActionListener(e -> {
            gameState.hasBacon = false;
            gameState.points += 1;
            baconButton.setBackground(new Color(0x000000));
            //remove(baconButton);


        });
        noBaconButton.setFocusPainted(false);
        noBaconButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        noBaconButton.setBounds(450,450, 200, 40);
        add(noBaconButton);

        JButton continueButton = new JButton("CONTINUE");
        continueButton.setFont(new Font("Arial", Font.BOLD, 16));
        continueButton.setBackground(new Color(0x94FF4F));
        continueButton.addActionListener(e -> {
            frame.showPanel("Sauce");
        });
        continueButton.setFocusPainted(false);
        continueButton.setBorder(BorderFactory.createLineBorder(new Color(0x000000)));
        continueButton.setBounds(300,500, 200, 40);
        add(continueButton);


        JLabel sesameSeedLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/sesameseeds.png")));
        sesameSeedLabel.setBounds(200,70,100,200);
        add(sesameSeedLabel);

        JLabel plainBunLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/Plain Bun.png")));
        plainBunLabel.setBounds(500,70,100,200);
        add(plainBunLabel);

        JLabel baconLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/bacon.png")));
        baconLabel.setBounds(200,280,100,200);
        add(baconLabel);

        JLabel noBaconLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/nobacon.png")));
        noBaconLabel.setBounds(500,280,100,200);
        add(noBaconLabel);
    }}