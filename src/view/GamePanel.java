package view;

import model.*;
import controller.InputController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * GamePanel
 * ---------
 * Panel principal del juego Snake.
 * Controla serpiente, comida, temporizador, vidas y puntaje.
 */
public class GamePanel extends JPanel implements ActionListener {

    private Snake snake;
    private Food food;
    private Timer timer;

    private final int cellSize = 20;
    private final int gridWidth = 30;
    private final int gridHeight = 20;

    private InfoPanel infoPanel;
    private ScoreBoard scoreBoard; // EN: central score tracker and display / ES: rastreador y visualizador central del puntaje

    private int lives = 3;
    private int currentDelay = 140; // velocidad en ms
    private int currentMode = 0;    // 0: Básica, 1: Dragón, 2: Gusano

    private int foodCounter = 0; // contador de comidas generadas

    // Constructor: recibe InfoPanel (con ScoreBoard integrado), configura teclado y arranca juego
    public GamePanel(InfoPanel infoPanel) {
        this.infoPanel = infoPanel;
        this.scoreBoard = infoPanel.getScoreBoard();

        setFocusable(true);
        addKeyListener(new InputController(this));
        startGameWithMenu();
    }

    // Menú de selección de modalidad y reinicio de partida completa
    public void startGameWithMenu() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }

        lives = 3;
        scoreBoard.reset(); // EN: reset score at the start of every new game / ES: reinicia el puntaje al iniciar cada nueva partida
        foodCounter = 0;

        String[] options = {"Serpiente", "Dragón", "Gusano"};
        int choice = JOptionPane.showOptionDialog(
                this,
                "Selecciona Dificultad:",
                "Menú de Juego",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[currentMode]
        );

        switch (choice) {
            case 1 -> { currentMode = 1; currentDelay = 100; } // Dragón
            case 2 -> { currentMode = 2; currentDelay = 180; } // Gusano
            default -> { currentMode = 0; currentDelay = 140; } // Serpiente
        }

        initRound();
        requestFocusInWindow();
    }

    // Inicializa una ronda: crea serpiente, comida y timer
    private void initRound() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }

        snake = switch (currentMode) {
            case 1 -> new DragonSnake(5, 5);
            case 2 -> new WormSnake(5, 5);
            default -> new BasicSnake(5, 5);
        };

        boolean isDragonMode = (snake instanceof DragonSnake);
        food = new Food(gridWidth, gridHeight, isDragonMode, foodCounter, snake.getSegments());

        infoPanel.updateLives(lives);
        scoreBoard.refresh(snake); // EN: refresh score display for the current round / ES: actualiza la visualización del puntaje para la ronda actual

        timer = new Timer(currentDelay, this);
        timer.start();
        requestFocusInWindow();
    }

    // Dibuja fondo, comida y serpiente
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (snake instanceof BasicSnake) {
            g.setColor(new Color(144, 238, 144));
        } else if (snake instanceof DragonSnake) {
            g.setColor(new Color(135, 206, 250));
        } else if (snake instanceof WormSnake) {
            g.setColor(new Color(245, 245, 19));
        }
        g.fillRect(0, 0, getWidth(), getHeight());

        food.draw(g, cellSize, snake);
        snake.draw(g, cellSize);
    }

    // Lógica principal: movimiento, colisiones y comida
    @Override
    public void actionPerformed(ActionEvent e) {
        snake.move();

        // Colisión con paredes
        if (snake.getHead().getX() < 0 || snake.getHead().getX() >= gridWidth ||
            snake.getHead().getY() < 0 || snake.getHead().getY() >= gridHeight) {
            loseLife();
            return;
        }

        // Colisión consigo mismo
        for (int i = 1; i < snake.getSegments().size(); i++) {
            SnakeSegment segment = snake.getSegments().get(i);
            if (snake.getHead().getX() == segment.getX() &&
                snake.getHead().getY() == segment.getY()) {
                loseLife();
                return;
            }
        }

        // Comer comida
        if (snake.getHead().getX() == food.getX() &&
            snake.getHead().getY() == food.getY()) {
            foodCounter++;
            boolean isDragonMode = (snake instanceof DragonSnake);
            food.respawn(gridWidth, gridHeight, isDragonMode, foodCounter, snake.getSegments());

            // Crecimiento y puntaje según modalidad
            if (snake instanceof BasicSnake) {
                snake.grow(2);
                scoreBoard.addPoints(10, snake); // EN: award 10 pts for basic mode / ES: otorga 10 puntos en modo básico

            } else if (snake instanceof DragonSnake) {
                if (food.getState() == FoodState.ROSTIZADO) {
                    snake.grow(4);
                    scoreBoard.addPoints(25, snake); // EN: award 25 pts for roasted food / ES: otorga 25 puntos por comida rostizada
                } else {
                    snake.grow(3);
                    scoreBoard.addPoints(10, snake); // EN: award 10 pts for normal food / ES: otorga 10 puntos por comida normal
                }

            } else if (snake instanceof WormSnake) {
                snake.grow(1);
                scoreBoard.addPoints(10, snake); // EN: award 10 pts for worm mode / ES: otorga 10 puntos en modo gusano
            }
        }

        repaint();
    }

    // Maneja pérdida de vida y reinicio de ronda o fin de juego
    private void loseLife() {
        lives--;
        infoPanel.updateLives(lives);

        if (lives > 0) {
            initRound();
        } else {
            timer.stop();
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Has perdido todas las vidas. ¿Quieres volver a jugar?",
                    "Game Over",
                    JOptionPane.YES_NO_OPTION
            );
            if (option == JOptionPane.YES_OPTION) {
                startGameWithMenu();
            } else {
                System.exit(0);
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(gridWidth * cellSize, gridHeight * cellSize);
    }

    public Snake getSnake() {
        return snake;
    }
}