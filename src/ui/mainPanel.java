package ui;

import javax.swing.*;
import java.awt.*;

public class mainPanel extends JPanel{
    private Window window;
//von Adam
    public mainPanel(Window window) {
        this.window = window;

        setLayout(new GridBagLayout());
        setBackground(new Color(40, 40, 40));
        //Verkocht Überschrift beim Menü
        JLabel title = new JLabel("VERKOCHT");
        title.setFont(new Font("Arial", Font.BOLD, 60));
        title.setForeground(Color.WHITE);
        //die Buttons für das Menü
        JButton playButton = new JButton("PLAY");
        JButton quitButton = new JButton("QUIT");

        playButton.setFont(new Font("Arial", Font.BOLD, 25));
        quitButton.setFont(new Font("Arial", Font.BOLD, 25));

        playButton.setPreferredSize(new Dimension(200, 60));
        quitButton.setPreferredSize(new Dimension(200, 60));
        //keyListener um das Spiel zu starten/schließen
        playButton.addActionListener(e -> window.startGame());

        quitButton.addActionListener(e -> System.exit(0));

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.setLayout(new GridLayout(2, 1, 0, 15));

        buttons.add(playButton);
        buttons.add(quitButton);
        //Panel für die Buttons
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttons.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(title);
        content.add(Box.createVerticalStrut(40));
        content.add(buttons);

        add(content);
    }
}