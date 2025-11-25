package model;

import java.awt.*;
import java.util.LinkedList;
import java.util.List;

/**
 * DragonSnake
 * -----------
 * Variante de serpiente estilo dragón con diseño personalizado:
 * - Cabeza hexagonal naranja
 * - Cuerpo de estrellas rojas
 * - Cola triangular roja
 * Implementa la interfaz Snake.
 */
public class DragonSnake implements Snake {
    private LinkedList<SnakeSegment> segments; // lista de segmentos que forman la serpiente
    private Direction direction;               // dirección actual de movimiento
    private int pendingGrowth;                 // cantidad de crecimiento pendiente

    // Constructor: crea la serpiente con una cabeza inicial y dirección hacia la derecha
    public DragonSnake(int startX, int startY) {
        segments = new LinkedList<>();
        segments.add(new SnakeSegment(startX, startY));
        direction = Direction.RIGHT;
        pendingGrowth = 0;
    }

    // Movimiento: agrega nueva cabeza según dirección y elimina cola si no hay crecimiento pendiente
    @Override
    public void move() {
        SnakeSegment head = segments.getFirst();
        int x = head.getX(), y = head.getY();

        switch (direction) {
            case UP -> y--;
            case DOWN -> y++;
            case LEFT -> x--;
            case RIGHT -> x++;
        }

        segments.addFirst(new SnakeSegment(x, y));
        if (pendingGrowth > 0) pendingGrowth--;
        else segments.removeLast();
    }

    // Crecimiento: acumula segmentos por crecer
    @Override
    public void grow(int length) {
        pendingGrowth += length;
    }

    // Dibujo personalizado:
    // - Cabeza hexagonal naranja
    // - Cuerpo de estrellas rojas
    // - Cola triangular roja
    @Override
    public void draw(Graphics g, int cellSize) {
        for (int i = 0; i < segments.size(); i++) {
            SnakeSegment seg = segments.get(i);
            int px = seg.getX() * cellSize;
            int py = seg.getY() * cellSize;

            if (i == 0) {
                // 🟧 Cabeza hexagonal
                g.setColor(Color.ORANGE);
                int[] xPoints = {
                    px + cellSize / 4,
                    px + 3 * cellSize / 4,
                    px + cellSize,
                    px + 3 * cellSize / 4,
                    px + cellSize / 4,
                    px
                };
                int[] yPoints = {
                    py,
                    py,
                    py + cellSize / 2,
                    py + cellSize,
                    py + cellSize,
                    py + cellSize / 2
                };
                g.fillPolygon(xPoints, yPoints, 6);

            } else if (i == segments.size() - 1) {
                // 🔻 Cola triangular
                g.setColor(Color.RED);
                int[] xPoints = {px, px + cellSize / 2, px + cellSize};
                int[] yPoints = {py, py + cellSize, py};
                g.fillPolygon(xPoints, yPoints, 3);

            } else {
                // 🔴 Cuerpo en forma de estrella
                g.setColor(Color.RED);
                int[] xPoints = new int[10];
                int[] yPoints = new int[10];
                int cx = px + cellSize / 2;
                int cy = py + cellSize / 2;
                int rOuter = cellSize / 2;
                int rInner = cellSize / 4;

                for (int j = 0; j < 10; j++) {
                    double angle = Math.PI / 5 * j;
                    int r = (j % 2 == 0) ? rOuter : rInner;
                    xPoints[j] = cx + (int)(Math.cos(angle) * r);
                    yPoints[j] = cy + (int)(Math.sin(angle) * r);
                }
                g.fillPolygon(xPoints, yPoints, 10);
            }
        }
    }

    // Cambia la dirección si no es opuesta
    @Override
    public void changeDirection(Direction dir) {
        if (dir != getOpposite(direction)) direction = dir;
    }

    @Override
    public Direction getDirection() {
        return direction;
    }

    @Override
    public SnakeSegment getHead() {
        return segments.getFirst();
    }

    @Override
    public List<SnakeSegment> getSegments() {
        return segments;
    }

    // Retorna la dirección opuesta (para evitar giros de 180°)
    private Direction getOpposite(Direction dir) {
        return switch (dir) {
            case UP -> Direction.DOWN;
            case DOWN -> Direction.UP;
            case LEFT -> Direction.RIGHT;
            case RIGHT -> Direction.LEFT;
        };
    }
}