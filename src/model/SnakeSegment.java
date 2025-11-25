package model;

/**
 * SnakeSegment
 * -------------
 * Representa un segmento de la serpiente en coordenadas de cuadrícula.
 * Cada segmento tiene una posición (x, y).
 */
public class SnakeSegment {
    private int x; // posición horizontal en la cuadrícula
    private int y; // posición vertical en la cuadrícula    

    /**
     * Constructor: crea un segmento en la posición inicial indicada.
     */
    public SnakeSegment(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // --- Getters: permiten acceder a la posición del segmento ---
    public int getX() { return x; }
    public int getY() { return y; }

    // --- Setters: permiten modificar la posición del segmento ---
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}