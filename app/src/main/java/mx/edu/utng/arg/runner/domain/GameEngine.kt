package mx.edu.utng.arg.runner.domain

import mx.edu.utng.arg.runner.data.GameState
import mx.edu.utng.arg.runner.data.Obstacle
import mx.edu.utng.arg.runner.data.ObstacleType

/**
 * GameEngine es el motor lógico del juego.
 * Se encarga de la física, colisiones y reglas.
 */
object GameEngine {

    private const val SCREEN_WIDTH = 400f
    private const val COLLISION_PADDING = 15f
    private const val MIN_OBSTACLE_DISTANCE = 300f

    /**
     * Actualiza el estado del juego en cada frame (60 veces por segundo).
     */
    fun updateGameState(currentState: GameState): GameState {
        if (currentState.isGameOver) return currentState

        // 1. Mover obstáculos hacia la izquierda
        val movedObstacles = currentState.obstacles.map { obstacle ->
            obstacle.copy(x = obstacle.x - currentState.gameSpeed)
        }

        // 2. Eliminar obstáculos que salieron de la pantalla
        val visibleObstacles = movedObstacles.filter { it.x > -100 }

        // 3. Generar nuevos obstáculos
        val obstacles = if (shouldSpawnObstacle(visibleObstacles)) {
            visibleObstacles + createNewObstacle()
        } else {
            visibleObstacles
        }

        // 4. Actualizar física del jugador (Gravedad y Salto)
        val (newPlayerY, newVelocity, newIsJumping) = updatePlayerPhysics(
            currentState.playerY,
            currentState.playerVelocity,
            currentState.isJumping
        )

        // 5. Detectar colisiones
        val collision = detectCollision(newPlayerY, obstacles)

        // 6. Calcular puntuación y dificultad
        val newScore = if (collision) currentState.score else currentState.score + 1
        val newSpeed = calculateGameSpeed(newScore)

        return currentState.copy(
            playerY = newPlayerY,
            playerVelocity = newVelocity,
            obstacles = obstacles,
            score = newScore,
            isGameOver = collision,
            isJumping = newIsJumping,
            gameSpeed = newSpeed
        )
    }

    /**
     * Inicia el salto si el jugador está en el suelo.
     */
    fun jump(currentState: GameState): GameState {
        return if (!currentState.isJumping && !currentState.isGameOver) {
            currentState.copy(
                isJumping = true,
                playerVelocity = GameState.JUMP_VELOCITY
            )
        } else {
            currentState
        }
    }

    fun resetGame(): GameState {
        return GameState()
    }

    /**
     * Calcula la nueva posición Y basada en la velocidad y gravedad.
     */
    private fun updatePlayerPhysics(
        currentY: Float,
        currentVelocity: Float,
        isJumping: Boolean
    ): Triple<Float, Float, Boolean> {
        if (!isJumping) return Triple(0f, 0f, false)

        // Aplicar gravedad
        val newVelocity = currentVelocity + GameState.GRAVITY
        val newY = currentY + newVelocity

        // 1. Verificar si tocó el suelo
        if (newY >= 0f) return Triple(0f, 0f, false)

        // 2. Límite superior (techo invisible)
        if (newY < -GameState.MAX_JUMP_HEIGHT) {
            return Triple(-GameState.MAX_JUMP_HEIGHT, newVelocity, true)
        }

        return Triple(newY, newVelocity, true)
    }

    /**
     * Detecta si el jugador chocó con algún obstáculo.
     */
    private fun detectCollision(playerY: Float, obstacles: List<Obstacle>): Boolean {
        val padding = COLLISION_PADDING
        // Hitbox del jugador
        val playerLeft = 100f + padding
        val playerRight = 200f - padding
        val playerTop = playerY
        val playerBottom = playerY + 100f

        return obstacles.any { obstacle ->
            // Hitbox del obstáculo
            val obstacleLeft = obstacle.x
            val obstacleRight = obstacle.x + Obstacle.WIDTH
            val obstacleTop = 0f
            val obstacleBottom = Obstacle.HEIGHT

            // Lógica de intersección de rectángulos
            playerRight > obstacleLeft &&
                    playerLeft < obstacleRight &&
                    playerBottom > obstacleTop &&
                    playerTop < obstacleBottom
        }
    }

    private fun shouldSpawnObstacle(obstacles: List<Obstacle>): Boolean {
        if (obstacles.isEmpty()) return true
        val lastObstacle = obstacles.maxByOrNull { it.x } ?: return true
        return (SCREEN_WIDTH - lastObstacle.x) > MIN_OBSTACLE_DISTANCE
    }

    private fun createNewObstacle(): Obstacle {
        return Obstacle(
            x = SCREEN_WIDTH,
            type = ObstacleType.random()
        )
    }

    private fun calculateGameSpeed(score: Int): Float {
        val baseSpeed = 5f
        val speedIncrease = (score / 500) * 0.5f
        return baseSpeed + speedIncrease
    }
}