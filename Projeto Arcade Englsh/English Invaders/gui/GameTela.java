package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import logica.Arquivo;
import logica.Player;
import logica.Words;

public class GameTela extends JPanel {

    private static final int LARGURA = 600, ALTURA = 700;
    private final Nave nave;
    private final Timer timer;
    private boolean atirando = false;

    private java.util.List<Words> palavras = new java.util.ArrayList<>();
    private final java.util.List<Enemy> enemies = new java.util.ArrayList<>();
    private final java.util.Random random = new java.util.Random();

    private int spawnTimer = 0;

    private Player jogador = new Player("Jogador", 0);

//contrutores

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        if (nave.estaViva()) {
            nave.desenhar(g2);
            for (Enemy e : enemies) e.draw(g2);
        } else {
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.drawString("GAME OVER", LARGURA / 2 - 120, ALTURA / 2);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Monospaced", Font.BOLD, 14));
            g2.drawString("Pontos: " + jogador.getPonto(), 10, 40);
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
                nascerInimigos();
                moverInimigos();
                verificarColisoes();

            }
            repaint();
        });
    }

//Iniciar e Parar

    public void iniciar() {
        palavras = Arquivo.carregar();
        enemies.clear();
        spawnTimer = 0;
        jogador = new Player("Jogador", 0);
        requestFocusInWindow();
        timer.start();
        
    }

    public void parar() {
        timer.stop();
    }

//metodos de inimigos e verificaçoes 

    private void nascerInimigos() {
        spawnTimer++;
        if (spawnTimer >= 90 && !palavras.isEmpty()) {
            int x = random.nextInt(Math.max(1, getWidth() - 30));
            Words sorteada = palavras.get(random.nextInt(palavras.size()));
            enemies.add(new Enemy(x, 1 + random.nextDouble(), sorteada));
            spawnTimer = 0;
        }
    }

    private void moverInimigos() {
        for (int i = enemies.size() - 1; i >= 0; i--) {
            Enemy e = enemies.get(i);
            e.update();
            if (e.isOffScreen(getHeight())) {
                if (!e.getWords().exigeTraducao()) {
                    nave.perderVida();
                }
                enemies.remove(i);
            }
        }
    }

    private void verificarColisoes() {
        java.util.List<tiro> tiros = nave.getTiros();
        for (int t = tiros.size() - 1; t >= 0; t--) {
            for (int i = enemies.size() - 1; i >= 0; i--) {
                Enemy e = enemies.get(i);
                if (tiros.get(t).getBounds().intersects(e.getBounds())) {
                    tiros.remove(t);
                    enemies.remove(i);
                    tratarAcerto(e.getWords());
                    return;
                }
            }
        }
    }

    private void tratarAcerto(Words w) {
        if (!w.exigeTraducao()) {
            jogador.ganharPonto();
            return;
        }

        timer.stop();
        nave.setMovendoEsquerda(false);
        nave.setMovendoDireita(false);
        atirando = false;

        String resposta = JOptionPane.showInputDialog(
                this, "Traduza: " + w.getPalavra(), "Quiz",
                JOptionPane.QUESTION_MESSAGE);

        if (w.conferirTraducao(resposta)) {
            jogador.ganharPonto();
        } else {
            nave.perderVida();
        }

        timer.start();
        requestFocusInWindow();
}

//main
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Nave Espacial");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            GameTela game = new GameTela();
            frame.add(game);           
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.iniciar();
        });

    }
    
}