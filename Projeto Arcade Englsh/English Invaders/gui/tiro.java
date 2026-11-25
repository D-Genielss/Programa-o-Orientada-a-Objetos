package gui;

import java.awt.*;

public class tiro {

    private int x, y;
    private final int largura = 4;
    private final int altura = 12;
    private final int velocidade = 8;

    public tiro(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void trajetoria() {
        y -= velocidade;
    }

    public boolean saiuDaTela() {
        return y + altura < 0;
    }

    public void desenhar(Graphics2D g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, largura, altura);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }
    
}
