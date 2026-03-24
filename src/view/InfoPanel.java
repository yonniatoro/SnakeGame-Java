package view;

import javax.swing.*;
import java.awt.*;

/**
 * InfoPanel
 * ---------
 * EN: Information bar shown at the top of the game window.
 *     Displays remaining lives and embeds the ScoreBoard component
 *     for score tracking and display.
 *
 * ES: Barra de información que se muestra en la parte superior de la ventana del juego.
 *     Muestra las vidas restantes e incorpora el componente ScoreBoard
 *     para el seguimiento y la visualización del puntaje.
 */
public class InfoPanel extends JPanel {

    // EN: Label showing the player's remaining lives.
    // ES: Etiqueta que muestra las vidas restantes del jugador.
    private final JLabel livesLabel;

    // EN: ScoreBoard component responsible for score display.
    // ES: Componente ScoreBoard responsable de mostrar el puntaje.
    private final ScoreBoard scoreBoard;

    /**
     * EN: Constructor – builds the panel with a lives label and the given ScoreBoard.
     * ES: Constructor – construye el panel con una etiqueta de vidas y el ScoreBoard dado.
     *
     * @param scoreBoard EN: the ScoreBoard component to embed /
     *                   ES: el componente ScoreBoard a incorporar
     */
    public InfoPanel(ScoreBoard scoreBoard) {
        this.scoreBoard = scoreBoard;

        setLayout(new FlowLayout(FlowLayout.LEFT));
        setBackground(Color.LIGHT_GRAY);

        livesLabel = new JLabel("Vidas: 3   ");
        livesLabel.setFont(new Font("Georgia", Font.BOLD, 16));

        add(livesLabel);
        add(scoreBoard);
    }

    /**
     * EN: Updates the lives label shown in the panel.
     * ES: Actualiza la etiqueta de vidas mostrada en el panel.
     *
     * @param lives EN: remaining lives / ES: vidas restantes
     */
    public void updateLives(int lives) {
        livesLabel.setText("Vidas: " + lives + "   ");
    }

    /**
     * EN: Returns the embedded ScoreBoard so callers can update it directly.
     * ES: Retorna el ScoreBoard integrado para que los llamadores puedan actualizarlo directamente.
     *
     * @return EN: the ScoreBoard component / ES: el componente ScoreBoard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}