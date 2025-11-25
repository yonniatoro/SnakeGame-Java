package model;

/**
 * Score
 * -----
 * Maneja el puntaje del jugador.
 * - Puntaje actual
 * - Puntaje máximo por modalidad (Basic, Dragon, Worm)
 */
public class Score {

    private int points; // puntaje actual

    // Puntajes máximos individuales por modalidad
    private int highScoreBasic;
    private int highScoreDragon;
    private int highScoreWorm;

    /** Constructor: inicializa puntajes en cero. */
    public Score() {
        points = 0;
        highScoreBasic = 0;
        highScoreDragon = 0;
        highScoreWorm = 0;
    }

    /** Reinicia el puntaje actual al valor indicado. */
    public void reset(int value) {
        points = value;
    }

    /**
     * Suma puntos al puntaje actual.
     * También actualiza el puntaje máximo según la modalidad de la serpiente.
     */
    public void addPoints(int value, Snake snake) {
        points += value;

        if (snake instanceof BasicSnake) {
            if (points > highScoreBasic) {
                highScoreBasic = points;
            }
        } else if (snake instanceof DragonSnake) {
            if (points > highScoreDragon) {
                highScoreDragon = points;
            }
        } else if (snake instanceof WormSnake) {
            if (points > highScoreWorm) {
                highScoreWorm = points;
            }
        }
    }

    /** Retorna el puntaje actual. */
    public int getPoints() {
        return points;
    }

    /**
     * Retorna el puntaje máximo según la modalidad actual.
     */
    public int getHighScore(Snake snake) {
        if (snake instanceof BasicSnake) {
            return highScoreBasic;
        } else if (snake instanceof DragonSnake) {
            return highScoreDragon;
        } else if (snake instanceof WormSnake) {
            return highScoreWorm;
        }
        return 0;
    }
}