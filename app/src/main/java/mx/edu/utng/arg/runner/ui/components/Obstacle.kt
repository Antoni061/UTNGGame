package mx.edu.utng.arg.runner.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utng.arg.runner.data.Obstacle

/**
 * ObstacleComponent dibuja un obstáculo individual.
 * Es reutilizable: dibuja cualquier tipo de obstáculo (comida, alcohol, etc).
 */
@Composable
fun ObstacleComponent(
    obstacle: Obstacle,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            // offset mueve el obstáculo horizontalmente (eje X)
            .offset(x = obstacle.x.dp, y = 0.dp)
            .size(
                width = Obstacle.WIDTH.dp,
                height = Obstacle.HEIGHT.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Emoji del obstáculo
        Text(
            text = obstacle.type.emoji,
            fontSize = 50.sp
        )

        // Nombre pequeño debajo (opcional, ayuda a identificar)
        Text(
            text = obstacle.type.name,
            fontSize = 10.sp
        )
    }
}