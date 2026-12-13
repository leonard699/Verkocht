package ui;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.net.URL;

import verkocht.Table;
import verkocht.Verkocht;

public class gamePanel extends JPanel {
    private static final String BACKGROUND_PATH = "/Images/Hintergrund erste Version.png";
    private static final String POT_PATH = "/Images/Topf.png";
    private static final String OVEN_PATH = "/Images/Ofen.png";
    private static final String TABLE_WAITING_PATH = "/Images/tischwartet.png";
    private static final String TABLE_EATING_PATH = "/Images/tischmitessen.png";

    private Image background;
    private Image pot;
    private Image oven;
    private Image tableWaiting;
    private Image tableEating;

    public gamePanel() {
        setLayout(null);
        setBackground(Color.blue); // Fallback, falls das Bild nicht geladen wird

        // Eclipse kopiert Bilder aus src/ nach bin/, daher ueber den Classpath laden.
        URL url = getClass().getResource(BACKGROUND_PATH);
        ImageIcon icon = url != null
            ? new ImageIcon(url)
            : new ImageIcon("src" + BACKGROUND_PATH); // Fallback beim Start aus dem Projektordner

        if (icon.getIconWidth() > 0) {
            background = icon.getImage();
        } else {
            System.err.println("Hintergrundbild nicht gefunden: " + BACKGROUND_PATH);
        }

        // Topf laden
        URL potUrl = getClass().getResource(POT_PATH);
        ImageIcon potIcon = potUrl != null
            ? new ImageIcon(potUrl)
            : new ImageIcon("src" + POT_PATH);

        if (potIcon.getIconWidth() > 0) {
            pot = potIcon.getImage();
        } else {
            System.err.println("Topfbild nicht gefunden: " + POT_PATH);
        }
        
        // Ofen laden (Luca)
        URL ovenUrl = getClass().getResource(OVEN_PATH);
        ImageIcon ovenIcon = ovenUrl != null
                ? new ImageIcon(ovenUrl)
                : new ImageIcon("src" + OVEN_PATH);

        if (ovenIcon.getIconWidth() > 0) {
            oven = ovenIcon.getImage();
        } else {
            System.err.println("Ofenbild nicht gefunden: " + OVEN_PATH);
        }

        // Wartenden Tisch laden
        URL tableUrl = getClass().getResource(TABLE_WAITING_PATH);
        ImageIcon tableIcon = tableUrl != null
            ? new ImageIcon(tableUrl)
            : new ImageIcon("src" + TABLE_WAITING_PATH);

        if (tableIcon.getIconWidth() > 0) {
            tableWaiting = tableIcon.getImage();
        } else {
            System.err.println("Tischbild nicht gefunden: " + TABLE_WAITING_PATH);
        }

        // Tisch mit Essen laden
        URL tableEatingUrl = getClass().getResource(TABLE_EATING_PATH);
        ImageIcon tableEatingIcon = tableEatingUrl != null
            ? new ImageIcon(tableEatingUrl)
            : new ImageIcon("src" + TABLE_EATING_PATH);

        if (tableEatingIcon.getIconWidth() > 0) {
            tableEating = tableEatingIcon.getImage();
        } else {
            System.err.println("Tischbild nicht gefunden: " + TABLE_EATING_PATH);
        }

        // Tastatursteuerung mit Key Bindings: funktioniert ohne besonderen Fokus
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();
        int[] keys = { KeyEvent.VK_W, KeyEvent.VK_A, KeyEvent.VK_S, KeyEvent.VK_D };
        char[] directions = { 'w', 'a', 's', 'd' };

        for (int i = 0; i < keys.length; i++) {
            final char direction = directions[i];
            String actionName = "move-" + direction;

            inputMap.put(KeyStroke.getKeyStroke(keys[i], 0), actionName);
            actionMap.put(actionName, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Verkocht.player1.move(direction);
                    repaint();
                }
            });
        }

        // Regelmässig neu zeichnen, damit der Hinweistext wieder verschwindet
        Timer repaintTimer = new Timer(100, e -> repaint());
        repaintTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        }

        // Die drei Tische aus dem Spiel an ihren Positionen zeichnen.
        // Rot = wartender Tisch, Gruen = Tisch mit Essen.
        if (tableWaiting != null || tableEating != null) {
            Graphics2D g2d = (Graphics2D) g;
            Object interpolation = g2d.getRenderingHint(RenderingHints.KEY_INTERPOLATION);
            g2d.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );

            for (Table table : Verkocht.tables) {
                Image tableImage = table.isRed() ? tableWaiting : tableEating;
                if (tableImage == null) {
                    tableImage = tableWaiting != null ? tableWaiting : tableEating;
                }
                if (tableImage == null) {
                    continue;
                }

                g2d.drawImage(
                    tableImage,
                    table.getXCord(),
                    table.getYCord(),
                    Verkocht.TABLE_WIDTH,
                    Verkocht.TABLE_HEIGHT,
                    this
                );
            }

            if (interpolation != null) {
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, interpolation);
            }
        }

        // Topf und Spieler ueber dem Hintergrund zeichnen
        if (pot != null) {
            g.drawImage(
                pot,
                Verkocht.POT_X,
                	Verkocht.POT_Y,
                Verkocht.POT_SIZE,
                Verkocht.POT_SIZE,
                this
            );
        }
        if (oven != null) {
            g.drawImage(
                oven,
                Verkocht.OVEN_X,
                Verkocht.OVEN_Y,
                Verkocht.OVEN_SIZE,
                Verkocht.OVEN_SIZE,
                this
            );
        }

        Verkocht.player1.draw((Graphics2D) g, this);

        // Roter Hinweis neben dem Spieler, z. B. "Pizza +1"
        String pickupText = Verkocht.player1.getPickupText();
        if (pickupText != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(Color.RED);
            g2d.setFont(getFont().deriveFont(Font.BOLD, 20f));
            g2d.drawString(
                pickupText,
                Verkocht.player1.getX() + Verkocht.player1.getWidth() + 10,
                Verkocht.player1.getY() + Verkocht.player1.getHeight() / 2 + 7
            );
            g2d.dispose();
        }

        // Dankestext nach einer erfolgreichen Bestellung
        String orderText = Verkocht.player1.getOrderText();
        if (orderText != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(new Color(0, 120, 0));
            g2d.setFont(getFont().deriveFont(Font.BOLD, 20f));
            g2d.drawString(
                orderText,
                Verkocht.player1.getX(),
                Verkocht.player1.getY() + Verkocht.player1.getHeight() + 25
            );
            g2d.dispose();
        }
        drawHUD(g);
        
    }
    private void drawHUD(Graphics g){  
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(new Color(0, 0, 0, 170));
        g2d.fillRoundRect(15, 15, 260, 40, 15, 15);

        g2d.setColor(new Color(0, 0, 0, 170));
        g2d.fillRoundRect(1050, 15, 200, 40, 15, 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.setColor(Color.WHITE);
        String moneyText = "Geld: " + Verkocht.player1.getMoney() + "$";
        g2d.drawString(moneyText, 1060, 45);

        //crasht das game wenn es nicht auskommentiert ist
        if (Verkocht.orders.size() > 0) {
            String nextOrderText = "Nächste Bestellung: " + Verkocht.orders.get(0).getMeal().getName();
            g2d.drawString(nextOrderText, 20, 40);
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            g2d.setColor(Color.YELLOW);

            String ordersText = "Bestellungen: " + Verkocht.orders.size();
            g2d.drawString(ordersText, 20, 50);
        }else{
            g2d.drawString("Keine Bestellungen", 20, 40);
            
        g2d.dispose();
    }

    }
}
