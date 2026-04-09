import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame ventana = new JFrame("Juego de Memoria");
        GamePanel juego = new GamePanel();

        ventana.add(juego);
        ventana.setSize(500, 500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);

        juego.posicionarCartas();
    }
}