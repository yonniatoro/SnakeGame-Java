package model;

/**
 * FoodState
 * ---------
 * Enumeración que define los tipos de comida en el juego.
 * - NORMAL: comida estándar (+10 puntos).
 * - ROSTIZADO: comida especial, aparece cada 4 en modo Dragón (+25 puntos).
 */
public enum FoodState {
    NORMAL,     // comida estándar
    ROSTIZADO   // comida especial en modo Dragón
}