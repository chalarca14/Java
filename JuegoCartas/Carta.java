import java.awt.*;

public class Carta {

    public int x, y;
    public int tamaño;
    public int valor;
    public boolean volteada = false;

    public Carta(int valor, int tamaño) {
        this.valor = valor;
        this.tamaño = tamaño;
    }

    public void dibujar(Graphics g) {

        if (volteada) {
            g.setColor(Color.WHITE);
            g.fillRect(x, y, tamaño, tamaño);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString(String.valueOf(valor), x + tamaño/2 - 5, y + tamaño/2 + 5);

        } else {
            g.setColor(Color.GRAY);
            g.fillRect(x, y, tamaño, tamaño);
        }
    }

    public boolean contiene(int px, int py) {
        return px >= x - 2 && px <= x + tamaño + 2 &&
               py >= y - 2 && py <= y + tamaño + 2;
    }
}