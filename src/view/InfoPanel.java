package view;

import javax.swing.*;
import java.awt.*;

/**
 * InfoPanel
 * ---------
 * Panel de información que muestra:
 * - Vidas restantes
 * - Puntaje actual
 * - Puntaje máximo (individual por modalidad)
 */
public class InfoPanel extends JPanel {

    private JLabel livesLabel;
    private JLabel scoreLabel;
    private JLabel highScoreLabel;

    public InfoPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setBackground(Color.LIGHT_GRAY);

        livesLabel = new JLabel("Vidas: 3   ");
        scoreLabel = new JLabel("Puntaje: 0   ");
        highScoreLabel = new JLabel("Puntuación Máxima: 0");

        livesLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        scoreLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        highScoreLabel.setFont(new Font("Georgia", Font.BOLD, 16));

        add(livesLabel);
        add(scoreLabel);
        add(highScoreLabel);
    }

    /**
     * Actualiza las vidas mostradas en el panel.
     */
    public void updateLives(int lives) {
        livesLabel.setText("Vidas: " + lives);
    }

    /**
     * Actualiza el puntaje actual mostrado en el panel.
     */
    public void updateScore(int points) {
        scoreLabel.setText("Puntaje: " + points);
    }

    /**
     * Actualiza el puntaje máximo mostrado en el panel.
     * Este valor depende de la modalidad actual (Basic, Dragon, Worm).
     */
    public void updateHighScore(int highScore) {
        highScoreLabel.setText("Puntuación Máxima: " + highScore);
    }
}