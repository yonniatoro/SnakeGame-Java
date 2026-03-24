package app;

import view.GamePanel;
import view.InfoPanel;
import view.ScoreBoard;

import javax.swing.*;
import java.awt.*;

/**
 * SnakeGame
 * ---------
 * EN: Main class containing the entry point.
 *     Creates the game window, integrates InfoPanel (with embedded ScoreBoard)
 *     and GamePanel (the game board).
 *
 * ES: Clase principal con el método main.
 *     Crea la ventana del juego e integra InfoPanel (con ScoreBoard integrado)
 *     y GamePanel (el tablero del juego).
 */
public class SnakeGame {

    public static void main(String[] args) {
        // EN: Create the main window / ES: Crear ventana principal
        JFrame frame = new JFrame("Proyecto Final ☻");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // EN: Create ScoreBoard (tracks and displays the score) then embed it in InfoPanel
        // ES: Crear ScoreBoard (rastrea y muestra el puntaje) y luego incorporarlo en InfoPanel
        ScoreBoard scoreBoard = new ScoreBoard();
        InfoPanel infoPanel = new InfoPanel(scoreBoard);

        // EN: Create the game panel – it retrieves the ScoreBoard through InfoPanel
        // ES: Crear el panel del juego – obtiene el ScoreBoard a través de InfoPanel
        GamePanel gamePanel = new GamePanel(infoPanel);

        // EN: Add panels to the window / ES: Agregar los paneles a la ventana
        frame.add(infoPanel, BorderLayout.NORTH);   // EN: top bar: lives + score / ES: parte superior: vidas y puntaje
        frame.add(gamePanel, BorderLayout.CENTER);  // EN: centre: game board / ES: parte central: tablero del juego

        // EN: Size and display the window / ES: Ajustar ventana y mostrar
        frame.pack();                       // EN: fit to content / ES: ajusta tamaño según contenido
        frame.setLocationRelativeTo(null);  // EN: centre on screen / ES: centra la ventana en pantalla
        frame.setVisible(true);             // EN: make visible / ES: hace visible la ventana
    }
}