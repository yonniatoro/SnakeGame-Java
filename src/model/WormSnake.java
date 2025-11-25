package model;

import java.awt.Color;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;

/**
 * WormSnake
 * ---------
 * Variante de serpiente estilo gusano marrón.
 * - Se dibuja con rectángulos marrones (cabeza más oscura).
 * - Implementa la interfaz Snake.
 */
public class WormSnake implements Snake {
    private LinkedList<SnakeSegment> segments; // lista de segmentos que forman el cuerpo
    private Direction direction;               // dirección actual de movimiento
    private int pendingGrowth;                 // segmentos pendientes de crecer

    /**
     * Constructor: crea la serpiente gusano con una cabeza inicial.
     * La dirección inicial es hacia la derecha.
     */
    public WormSnake(int startX, int startY) {
        segments = new LinkedList<>();
        segments.add(new SnakeSegment(startX, startY)); // cabeza inicial
        direction = Direction.RIGHT;
        pendingGrowth = 0;
    }

    /**
     * Mueve la serpiente en la dirección actual.
     * - Se agrega una nueva cabeza en la dirección indicada.
     * - Si no hay crecimiento pendiente, se elimina la cola.
     */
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

        segments.addFirst(new SnakeSegment(x, y)); // nueva cabeza
        if (pendingGrowth > 0) {
            pendingGrowth--; // consumir crecimiento pendiente
        } else {
            segments.removeLast(); // mover cola
        }
    }

    /** Incrementa el crecimiento pendiente en la cantidad indicada. */
    @Override
    public void grow(int length) {
        pendingGrowth += length;
    }

    /**
     * Dibuja la serpiente en el tablero.
     * - La cabeza se dibuja en color rosado.
     * - El cuerpo en color marrón oscuro.
     */
    @Override
    public void draw(Graphics g, int cellSize) {
        for (int i = 0; i < segments.size(); i++) {
            SnakeSegment seg = segments.get(i);
            g.setColor(i == 0 ? Color.PINK : Color.DARK_GRAY);
            g.fillRect(seg.getX() * cellSize, seg.getY() * cellSize, cellSize, cellSize);
        }
    }

    /**
     * Cambia la dirección de movimiento.
     * No permite girar directamente hacia la dirección opuesta.
     */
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

    /** Retorna la dirección opuesta a la indicada. */
    private Direction getOpposite(Direction dir) {
        return switch (dir) {
            case UP -> Direction.DOWN;
            case DOWN -> Direction.UP;
            case LEFT -> Direction.RIGHT;
            case RIGHT -> Direction.LEFT;
        };
    }
}