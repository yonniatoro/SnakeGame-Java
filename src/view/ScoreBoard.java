package view;

import model.Score;
import model.Snake;

import javax.swing.*;
import java.awt.*;

/**
 * ScoreBoard / Tablero de Puntaje
 * --------------------------------
 * EN: A visual panel that tracks and displays the player's score.
 *     It delegates actual score storage to the Score model, and provides
 *     methods to add points, reset the score, and refresh the display.
 *
 * ES: Panel visual que rastrea y muestra el puntaje del jugador.
 *     Delega el almacenamiento del puntaje al modelo Score, y ofrece
 *     métodos para agregar puntos, reiniciar el puntaje y actualizar la vista.
 */
public class ScoreBoard extends JPanel {

    // EN: Internal model that holds the actual score values.
    // ES: Modelo interno que almacena los valores reales del puntaje.
    private final Score score;

    // EN: Label that shows the current score on screen.
    // ES: Etiqueta que muestra el puntaje actual en pantalla.
    private final JLabel currentScoreLabel;

    // EN: Label that shows the all-time high score for the active mode.
    // ES: Etiqueta que muestra el puntaje máximo del modo activo.
    private final JLabel highScoreLabel;

    /**
     * EN: Constructor – initialises the Score model and builds the display labels.
     * ES: Constructor – inicializa el modelo Score y construye las etiquetas de visualización.
     */
    public ScoreBoard() {
        score = new Score();

        setLayout(new FlowLayout(FlowLayout.LEFT));
        setOpaque(false); // EN: transparent so the parent panel's colour shows through
                          // ES: transparente para que se vea el color del panel padre

        currentScoreLabel = new JLabel("Puntaje: 0   ");
        highScoreLabel    = new JLabel("Puntuación Máxima: 0");

        Font labelFont = new Font("Georgia", Font.BOLD, 16);
        currentScoreLabel.setFont(labelFont);
        highScoreLabel.setFont(labelFont);

        add(currentScoreLabel);
        add(highScoreLabel);
    }

    /**
     * EN: Adds points to the current score and updates the on-screen display.
     *     The snake reference is required to track the high score per game mode.
     * ES: Suma puntos al puntaje actual y actualiza la visualización en pantalla.
     *     La referencia a la serpiente es necesaria para rastrear el puntaje máximo por modalidad.
     *
     * @param value EN: points to add / ES: puntos a agregar
     * @param snake EN: active snake (determines the game mode) / ES: serpiente activa (determina la modalidad)
     */
    public void addPoints(int value, Snake snake) {
        score.addPoints(value, snake);
        refresh(snake);
    }

    /**
     * EN: Returns the player's current score.
     * ES: Retorna el puntaje actual del jugador.
     *
     * @return EN: current score / ES: puntaje actual
     */
    public int getPoints() {
        return score.getPoints();
    }

    /**
     * EN: Returns the high score for the mode associated with the given snake.
     * ES: Retorna el puntaje máximo para la modalidad asociada con la serpiente dada.
     *
     * @param snake EN: active snake / ES: serpiente activa
     * @return EN: high score for the current mode / ES: puntaje máximo del modo actual
     */
    public int getHighScore(Snake snake) {
        return score.getHighScore(snake);
    }

    /**
     * EN: Resets the current score to zero. Called at the start of every new game.
     * ES: Reinicia el puntaje actual a cero. Se llama al inicio de cada nueva partida.
     */
    public void reset() {
        score.reset(0);
        currentScoreLabel.setText("Puntaje: 0   ");
        highScoreLabel.setText("Puntuación Máxima: 0");
    }

    /**
     * EN: Refreshes the score labels to reflect the latest values.
     *     Called after points are added or at the start of a round.
     * ES: Actualiza las etiquetas de puntaje para reflejar los valores más recientes.
     *     Se llama después de agregar puntos o al inicio de una ronda.
     *
     * @param snake EN: active snake used to look up the mode's high score /
     *              ES: serpiente activa utilizada para obtener el puntaje máximo del modo
     */
    public void refresh(Snake snake) {
        currentScoreLabel.setText("Puntaje: " + score.getPoints() + "   ");
        highScoreLabel.setText("Puntuación Máxima: " + score.getHighScore(snake));
    }
}
