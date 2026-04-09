import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.Timer;

public class GamePanel extends JPanel {

    int filas = 4;
    int cols = 4;
    int tamaño = 80;
    int espacio = 10;

    int vidas = 5;
    int vidasMax = 5;
    int puntos = 0;

    boolean gameOver = false;
    Rectangle botonReintentar = new Rectangle();

    ArrayList<Carta> cartas = new ArrayList<>();
    Carta primera = null;
    Carta segunda = null;

    public GamePanel() {

        setBackground(Color.BLACK);

        crearCartas();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                manejarClick(e.getX(), e.getY());
            }
        });

        SwingUtilities.invokeLater(() -> posicionarCartas());
    }

    private void crearCartas() {

        int total = (filas * cols) / 2;
        ArrayList<Integer> valores = new ArrayList<>();

        for (int i = 1; i <= total; i++) {
            valores.add(i);
            valores.add(i);
        }

        Collections.shuffle(valores);

        for (int v : valores) {
            cartas.add(new Carta(v, tamaño));
        }
    }

    public void posicionarCartas() {

        int anchoTablero = cols * tamaño + (cols - 1) * espacio;
        int altoTablero = filas * tamaño + (filas - 1) * espacio;

        int inicioX = (getWidth() - anchoTablero) / 2;
        int inicioY = (getHeight() - altoTablero) / 2;

        for (int i = 0; i < cartas.size(); i++) {

            int f = i / cols;
            int c = i % cols;

            Carta carta = cartas.get(i);

            carta.x = inicioX + c * (tamaño + espacio);
            carta.y = inicioY + f * (tamaño + espacio);
        }
    }

    public void manejarClick(int x, int y) {

        // 🔥 GAME OVER → SOLO BOTÓN FUNCIONA
        if (gameOver) {

            if (botonReintentar.contains(x, y)) {
                reiniciarJuego();
            }

            return;
        }

        if (primera != null && segunda != null)
            return;

        for (Carta c : cartas) {

            if (c.contiene(x, y) && !c.volteada) {

                c.volteada = true;

                if (primera == null) {
                    primera = c;
                } else if (segunda == null && c != primera) {
                    segunda = c;
                    verificarPareja();
                }

                repaint();
                break;
            }
        }
    }

    public void reiniciarJuego() {

        cartas.clear();
        primera = null;
        segunda = null;

        puntos = 0;
        vidas = vidasMax;
        gameOver = false;

        crearCartas();
        posicionarCartas();

        repaint();
    }

    private void verificarPareja() {

        Timer t = new Timer(700, e -> {

            if (primera.valor == segunda.valor) {
                puntos += 10;
            } else {
                primera.volteada = false;
                segunda.volteada = false;
                vidas--;

                if (vidas <= 0) {
                    gameOver = true;
                }
            }

            primera = null;
            segunda = null;

            repaint();
        });

        t.setRepeats(false);
        t.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Carta c : cartas) {
            c.dibujar(g);
        }

        // PUNTOS
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(Color.WHITE);
        g.drawString("Puntos: " + puntos, 20, 30);

        // VIDAS
        g.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

        String corazones = "";
        for (int i = 0; i < vidasMax; i++) {
            corazones += (i < vidas) ? "❤️ " : "🤍 ";
        }

        FontMetrics fm = g.getFontMetrics();
        int x = getWidth() - fm.stringWidth(corazones) - 20;

        g.drawString(corazones, x, 30);

        // GAME OVER
        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, getWidth(), getHeight());

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", getWidth() / 2 - 140, getHeight() / 2 - 40);

            // BOTÓN REINTENTAR
            int anchoBtn = 160;
            int altoBtn = 50;

            int xBtn = getWidth() / 2 - anchoBtn / 2;
            int yBtn = getHeight() / 2 + 20;

            botonReintentar.setBounds(xBtn, yBtn, anchoBtn, altoBtn);

            g.setColor(Color.WHITE);
            g.fillRect(xBtn, yBtn, anchoBtn, altoBtn);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Reintentar", xBtn + 25, yBtn + 30);
        }
    }
}