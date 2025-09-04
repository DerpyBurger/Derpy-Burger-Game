package org.derpyburger;
import javax.swing.*;
import java.awt.*;



public class GameFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private GameState gameState;

    public GameFrame() {

        setTitle("Burger Game");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        gameState = new GameState();

        mainPanel.add(new StartPanel(this, gameState), "Start");
        mainPanel.add(new SquashPanel(this, gameState), "Squash");
        mainPanel.add(new SeasoningPanel(this, gameState), "Seasoning");
        mainPanel.add(new FlipPanel(this, gameState), "Flip");
        mainPanel.add(new ToppingPanel(this, gameState), "Toppings");
        mainPanel.add(new SaucePanel(this, gameState), "Sauce");
        mainPanel.add(new ResultPanel(this, gameState), "Result");
        mainPanel.add(new FailPanel(this, gameState), "Fail");

        add(mainPanel);
        showPanel("Start");

    }

    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameFrame().setVisible(true) );
    }

}
