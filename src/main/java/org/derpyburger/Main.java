package org.derpyburger;

public class Main {
    public static void main(String[] args) {
        System.out.println("Launching DerpyBurgerGame...");

        try {
            javax.swing.SwingUtilities.invokeLater(() -> {
                GameFrame frame = new GameFrame();
                frame.setVisible(true);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
