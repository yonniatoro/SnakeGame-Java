package model;

import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * Food
 * ----
 * Representa la comida en el juego Snake.
 * - Puede ser NORMAL (+10 puntos).
 * - Puede ser ROSTIZADO (+25 puntos, cada 4 en modo Dragón).
 * - Siempre se genera en una celda libre (no ocupada por la serpiente).
 */
public class Food {
    private int x, y;           // posición en la cuadrícula
    private FoodState state;    // tipo de comida
    private Random random = new Random();

    // Constructor: genera comida inicial en una celda libre
    public Food(int gridWidth, int gridHeight, boolean isDragonMode, int foodCounter, List<SnakeSegment> segments) {
        respawn(gridWidth, gridHeight, isDragonMode, foodCounter, segments);
    }

    // Reaparece la comida en una posición aleatoria libre
    public void respawn(int gridWidth, int gridHeight, boolean isDragonMode, int foodCounter, List<SnakeSegment> segments) {
        java.util.List<Point> freeCells = new java.util.ArrayList<>();

        // Buscar todas las celdas libres del tablero
        for (int i = 0; i < gridWidth; i++) {
            for (int j = 0; j < gridHeight; j++) {
                boolean occupied = false;
                for (SnakeSegment segment : segments) {
                    if (segment.getX() == i && segment.getY() == j) {
                        occupied = true;
                        break;
                    }
                }
                if (!occupied) {
                    freeCells.add(new Point(i, j));
                }
            }
        }

        // Si no hay celdas libres, no se genera comida
        if (freeCells.isEmpty()) {
            return;
        }

        // Seleccionar celda aleatoria de las libres
        Point chosen = freeCells.get(random.nextInt(freeCells.size()));
        x = chosen.x;
        y = chosen.y;

        // Definir estado de la comida
        if (isDragonMode && foodCounter % 4 == 0) {
            state = FoodState.ROSTIZADO;
        } else {
            state = FoodState.NORMAL;
        }
    }

    // Dibuja la comida según su estado y modalidad
    public void draw(Graphics g, int cellSize, Snake snake) {
        int px = x * cellSize;
        int py = y * cellSize;

        if (state == FoodState.ROSTIZADO) {
            g.setColor(Color.DARK_GRAY);
            g.fillOval(px, py, cellSize, cellSize);
            g.setColor(Color.RED);
            g.drawString("R", px + cellSize / 4, py + cellSize / 2);
        } else {
            // Color de comida NORMAL según modalidad
            if (snake instanceof BasicSnake) {
                g.setColor(Color.YELLOW);
            } else if (snake instanceof DragonSnake) {
                g.setColor(Color.GREEN);
            } else if (snake instanceof WormSnake) {
                g.setColor(Color.BLUE);
            }
            g.fillRect(px, py, cellSize, cellSize);
        }
    }

    // --- Getters ---
    public int getX() { return x; }
    public int getY() { return y; }
    public FoodState getState() { return state; }
}