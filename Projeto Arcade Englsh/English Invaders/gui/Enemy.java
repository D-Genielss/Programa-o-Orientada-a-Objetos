package gui;

import logica.*;

import java.awt.*;

public class Enemy {

    private double x, y;
    private final int size = 30;
    private final double speed;
    private final Words words;

    public Enemy(int x, double speed, Words words) {
        this.x = x;
        this.y = -size;
        this.speed = speed;
        this.words = words;
    }

    public void update() {
        y += speed;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(128, 0, 200));
        g.fillRect((int) x, (int) y, size, size);

        g.setFont(new Font("Monospaced", Font.BOLD, 14));
        FontMetrics fm = g.getFontMetrics();
        String texto = words.getPalavra();
        int textX = (int) x + (size - fm.stringWidth(texto)) / 2;
        g.setColor(Color.WHITE);
        g.drawString(texto, textX, (int) y - 5);
    }

    public boolean isOffScreen(int screenHeight) {
        return y > screenHeight;
    }

    public Words getWords() {
        return words;
    }

    public Rectangle getBounds() {
        return new Rectangle((int) x, (int) y, size, size);
    }
}