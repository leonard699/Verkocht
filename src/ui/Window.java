package ui;

import javax.swing.JFrame;

public class Window extends JFrame {

    public Window() {
        super("Verkocht");

        setSize(1280, 720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        showMainMenu();
        setVisible(true);
    }

    public void showMainMenu() {
        setContentPane(new mainPanel(this));
        revalidate();
        repaint();
    }

    public void startGame() {
        setContentPane(new gamePanel());
        revalidate();
        repaint();
    }
}