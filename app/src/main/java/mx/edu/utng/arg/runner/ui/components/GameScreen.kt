package mx.edu.utng.arg.runner.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utng.arg.runner.ui.GameViewModel

/**
 * GameScreen es la pantalla principal.
 * Escucha el estado del ViewModel y dibuja la UI correspondiente.
 */
@Composable
fun GameScreen(viewModel: GameViewModel) {
    // Observamos el estado (se actualiza automáticamente)
    val gameState by viewModel.gameState.collectAsState()

    // Iniciamos el juego al entrar a la pantalla
    LaunchedEffect(key1 = "game_start") {
        viewModel.startGame()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF87CEEB)) // Fondo Cielo
            .pointerInput(Unit) {
                // Detectar toque en cualquier parte para saltar
                detectTapGestures {
                    viewModel.onJump()
                }
            }
    ) {
        // 1. SUELO
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .align(Alignment.BottomCenter)
                .background(Color(0xFF228B22)) // Verde pasto
        )

        // 2. JUGADOR
        PlayerCharacter(
            modifier = Modifier.align(Alignment.BottomStart),
            yOffset = gameState.playerY
        )

        // 3. OBSTÁCULOS
        gameState.obstacles.forEach { obstacle ->
            ObstacleComponent(
                obstacle = obstacle,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }

        // 4. HUD (Puntuación)
        Text(
            text = "Puntos: ${gameState.score}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        )

        // 5. INSTRUCCIONES
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        ) {
            Text(
                text = "UTNG Runner",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2)
            )
            Text(
                text = "Toca para saltar",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }

        // 6. DIÁLOGO GAME OVER
        if (gameState.isGameOver) {
            GameOverDialog(
                score = gameState.score,
                onRestart = { viewModel.restartGame() }
            )
        }
    }
}