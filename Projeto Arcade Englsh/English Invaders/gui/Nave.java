package gui;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Nave {

    private int x, y;
    private final int largura = 40, altura = 40;
    private int velocidade = 5;

    private int vidas = 3;

    private boolean movendoEsquerda, movendoDireita;

    private final List<tiro> tiros = new ArrayList<>();
    private long ultimoTiro = 0;

     public Nave(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void perderVida(){
        if (vidas > 0) vidas--;
    }

    public boolean estaViva(){
        return vidas > 0; 
    }

    public int getVidas(){ 
        return vidas; 
    }

    public void setMovendoEsquerda(boolean b){ 
        movendoEsquerda = b;
    }
    public void setMovendoDireita(boolean b){ 
        movendoDireita = b;
    }

    public void atualizar(int larguraTela) {
        if(movendoEsquerda){
            x -= velocidade;
        }

        if(movendoDireita){
            x += velocidade;
        }

        if(x < 0){ 
            x = 0;
        }

        if(x + largura > larguraTela){
            x = larguraTela - largura;
        }

        // atualiza os tiros e remove os que saíram
        Iterator<tiro> it = tiros.iterator();
        while(it.hasNext()) {
            tiro t = it.next();
            t.trajetoria();
            if (t.saiuDaTela()) it.remove();
        }       
    }

    public void atirar() {
    long agora = System.currentTimeMillis();

    if(agora - ultimoTiro >= 250){

        tiros.add(new tiro(x + largura / 2 - 2, y));
        ultimoTiro = agora;

    }
    }
    public void desenhar(Graphics2D g) {
        for (tiro t : tiros) t.desenhar(g);
       
        Polygon corpo = new Polygon(
            new int[]{x + largura / 2, x, x + largura},
            new int[]{y, y + altura, y + altura}, 3);
        g.setColor(Color.CYAN);
        g.fillPolygon(corpo);
    }

    public void desenharVidas(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.drawString("Vidas:", 10, 20);
        g.setColor(Color.RED);
        for (int i = 0; i < vidas; i++) {
            g.fillRect(60 + i * 20, 10, 14, 14);
        }
    }

    public java.awt.Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }

    public List<tiro> getTiros() {
        return tiros;
    }
    
}
