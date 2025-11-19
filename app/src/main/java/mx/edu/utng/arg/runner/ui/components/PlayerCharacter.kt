package mx.edu.utng.arg.runner.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * PlayerCharacter dibuja el alumno UTNG.
 * Es "Stateless": solo recibe su posición Y y se dibuja.
 */
@Composable
fun PlayerCharacter(
    modifier: Modifier = Modifier,
    yOffset: Float // Posición vertical (cambia al saltar)
) {
    Box(
        modifier = modifier
            // offset mueve el componente (x=100 es fijo, y cambia)
            .offset(x = 100.dp, y = yOffset.dp)
            .size(100.dp),
        contentAlignment = Alignment.Center
    ) {
        // Usamos un emoji como gráfico
        Text(
            text = "🧑‍🎓",
            fontSize = 60.sp
        )
    }
}