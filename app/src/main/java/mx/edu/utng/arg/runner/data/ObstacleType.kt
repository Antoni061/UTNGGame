package mx.edu.utng.arg.runner.data

/**
 * ObstacleType representa los diferentes tipos de obstáculos (malos hábitos).
 * Usamos sealed class para tener una lista fija y cerrada de opciones.
 */
sealed class ObstacleType(
    val emoji: String,
    val name: String,
    val description: String
) {
    // Obstáculo 1: Comida Chatarra
    object JunkFood : ObstacleType(
        emoji = "🍔",
        name = "Comida Chatarra",
        description = "La mala alimentación afecta tu rendimiento"
    )

    // Obstáculo 2: Alcohol
    object Alcohol : ObstacleType(
        emoji = "🍺",
        name = "Alcohol",
        description = "El alcohol daña tu cerebro y futuro"
    )

    // Obstáculo 3: Drogas
    object Drugs : ObstacleType(
        emoji = "\uD83D\uDEAC", // Emoji de cigarro/sustancia
        name = "Drogas",
        description = "Las drogas destruyen tus sueños"
    )

    companion object {
        // Función para obtener un obstáculo aleatorio
        fun random(): ObstacleType {
            return when ((0..2).random()) {
                0 -> JunkFood
                1 -> Alcohol
                else -> Drugs
            }
        }
    }
}