package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import view.GamePanel;
import model.Direction;

/**
 * InputController
 * ---------------
 * Controlador de teclado para el juego Snake.
 * - Captura las flechas para mover la serpiente.
 * - Captura la tecla ESC para volver al menú de selección.
 */
public class InputController extends KeyAdapter {
    private GamePanel gamePanel; // referencia al panel principal del juego

    /** Constructor: recibe el panel de juego para poder modificar su estado. */
    public InputController(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    /**
     * Detecta las teclas presionadas y ejecuta la acción correspondiente.
     * - Flechas: cambian la dirección de la serpiente.
     * - ESC: reinicia el juego mostrando el menú de selección.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> gamePanel.getSnake().changeDirection(Direction.UP);
            case KeyEvent.VK_DOWN -> gamePanel.getSnake().changeDirection(Direction.DOWN);
            case KeyEvent.VK_LEFT -> gamePanel.getSnake().changeDirection(Direction.LEFT);
            case KeyEvent.VK_RIGHT -> gamePanel.getSnake().changeDirection(Direction.RIGHT);

            case KeyEvent.VK_ESCAPE -> {
                gamePanel.startGameWithMenu(); // reinicia el juego con menú
            }
        }
    }
}