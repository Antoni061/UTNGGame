package mx.edu.utng.arg.runner.data

/**
 * GameState representa el estado completo del juego.
 * Es inmutable (val), lo que significa que creamos una copia nueva para cada frame.
 */
data class GameState(
    val playerY: Float = 0f,           // Altura del jugador (0 = suelo)
    val playerVelocity: Float = 0f,    // Velocidad vertical (para física de salto)
    val obstacles: List<Obstacle> = emptyList(),
    val score: Int = 0,
    val isGameOver: Boolean = false,
    val isJumping: Boolean = false,
    val gameSpeed: Float = 5f          // Velocidad de desplazamiento
) {
    companion object {
        // Constantes de física
        const val MAX_JUMP_HEIGHT = 300f
        const val JUMP_VELOCITY = -22f // Velocidad inicial de salto (hacia arriba)
        const val GRAVITY = 0.9f       // Gravedad (hacia abajo)
    }
}

/**
 * Representa un obstáculo individual en la pantalla.
 */
data class Obstacle(
    val x: Float,             // Posición horizontal
    val type: ObstacleType    // Tipo de mal hábito
) {
    companion object {
        const val WIDTH = 80f
        const val HEIGHT = 80f
    }
}