package model;

import java.awt.Graphics;
import java.util.List;

/**
 * Snake
 * -----
 * Interfaz común para todas las variantes de serpiente.
 * Define los métodos esenciales que deben implementar
 * las clases concretas (BasicSnake, DragonSnake, WormSnake).
 */
public interface Snake {
    /** Mueve la serpiente en la dirección actual. */
    void move();

    /** Incrementa el crecimiento pendiente en la cantidad indicada. */
    void grow(int length);

    /** Dibuja la serpiente en el tablero. */
    void draw(Graphics g, int cellSize);

    /** Cambia la dirección de movimiento. */
    void changeDirection(Direction dir);

    /** Retorna la dirección actual de la serpiente. */
    Direction getDirection();

    /** Retorna el segmento que corresponde a la cabeza. */
    SnakeSegment getHead();

    /** Retorna la lista completa de segmentos del cuerpo. */
    List<SnakeSegment> getSegments();
}