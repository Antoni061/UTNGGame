package mx.edu.utng.arg.runner.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

/**
 * GameOverDialog muestra una ventana emergente cuando el jugador pierde.
 */
@Composable
fun GameOverDialog(
    score: Int,
    onRestart: () -> Unit
) {
    // Dialog impide interactuar con el fondo hasta que se cierre
    Dialog(onDismissRequest = { /* No permitir cerrar tocando afuera */ }) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(24.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Título
                Text(
                    text = "¡Game Over!",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD32F2F) // Rojo
                )

                // Emoji triste
                Text(text = "😢", fontSize = 48.sp)

                // Mensaje
                Text(
                    text = "Los malos hábitos te alcanzaron.\nTu salud es tu mejor inversión.",
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    color = Color.DarkGray
                )

                // Puntuación
                Box(
                    modifier = Modifier
                        .background(Color(0xFF1976D2), RoundedCornerShape(8.dp))
                        .padding(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Puntuación: $score",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                // Botón de Reiniciar
                Button(
                    onClick = onRestart,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) {
                    Text("🔄 Reintentar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}