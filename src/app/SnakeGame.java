package app;

import view.GamePanel;
import view.InfoPanel;
import model.Score;

import javax.swing.*;
import java.awt.*;

/**
 * SnakeGame
 * ---------
 * Clase principal con el método main.
 * - Crea la ventana del juego.
 * - Integra InfoPanel (información/puntaje) y GamePanel (tablero).
 */
public class SnakeGame {

    public static void main(String[] args) {
        // Crear ventana principal
        JFrame frame = new JFrame("Proyecto Final ☻");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Crear objetos de información y puntaje
        InfoPanel infoPanel = new InfoPanel();
        Score score = new Score();

        // Crear panel del juego con integración de InfoPanel y Score
        GamePanel gamePanel = new GamePanel(infoPanel, score);

        // Agregar los paneles a la ventana
        frame.add(infoPanel, BorderLayout.NORTH);   // parte superior: puntaje y vidas
        frame.add(gamePanel, BorderLayout.CENTER); // parte central: tablero del juego

        // Ajustar ventana y mostrar
        frame.pack();                  // ajusta tamaño según contenido
        frame.setLocationRelativeTo(null); // centra la ventana en pantalla
        frame.setVisible(true);        // hace visible la ventana
    }
}