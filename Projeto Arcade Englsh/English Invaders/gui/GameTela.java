package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameTela extends JPanel {

    private static final int LARGURA = 600, ALTURA = 700;
    private final Nave nave;
    private final Timer timer;
    private boolean atirando = false;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        if (nave.estaViva()) {
            nave.desenhar(g2);
        } else {
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.drawString("GAME OVER", LARGURA / 2 - 120, ALTURA / 2);
        }
        nave.desenharVidas(g2);
    }
    

    public GameTela() {
        setPreferredSize(new Dimension(LARGURA, ALTURA));
        setBackground(Color.BLACK);
        setFocusable(true);

        nave = new Nave(LARGURA / 2 - 20, ALTURA - 80);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:  nave.setMovendoEsquerda(true); break;
                    case KeyEvent.VK_RIGHT: nave.setMovendoDireita(true);  break;
                    case KeyEvent.VK_SPACE: atirando = true;               break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:  nave.setMovendoEsquerda(false); break;
                    case KeyEvent.VK_RIGHT: nave.setMovendoDireita(false);  break;
                    case KeyEvent.VK_SPACE: atirando = false;               break;
                }
            }
        });

        timer = new Timer(16, e -> {
            if (nave.estaViva()) {
                if (atirando) nave.atirar();
                nave.atualizar(getWidth());
            }
            repaint();
        });
        timer.start();
    }

    public void iniciar() {

        requestFocusInWindow();
        timer.start();
        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Nave Espacial");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GameTela());
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
    
}