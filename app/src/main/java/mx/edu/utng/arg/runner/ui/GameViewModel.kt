package mx.edu.utng.arg.runner.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mx.edu.utng.arg.runner.data.GameState
import mx.edu.utng.arg.runner.domain.GameEngine

/**
 * GameViewModel conecta la UI con la lógica del juego.
 * Ejecuta el bucle del juego (Game Loop) usando corrutinas.
 */
class GameViewModel : ViewModel() {

    // Estado observable para la UI
    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val frameDelayMillis = 16L // ~60 FPS
    private var isGameLoopRunning = false

    /**
     * Inicia el bucle del juego.
     */
    fun startGame() {
        _gameState.value = GameEngine.resetGame()

        if (isGameLoopRunning) return
        isGameLoopRunning = true

        viewModelScope.launch {
            while (isGameLoopRunning && !_gameState.value.isGameOver) {
                // Actualizamos el estado usando el motor
                _gameState.value = GameEngine.updateGameState(_gameState.value)
                delay(frameDelayMillis)
            }
            isGameLoopRunning = false
        }
    }

    /**
     * Acción de saltar (llamada desde la UI)
     */
    fun onJump() {
        _gameState.value = GameEngine.jump(_gameState.value)
    }

    fun restartGame() {
        startGame()
    }

    override fun onCleared() {
        super.onCleared()
        isGameLoopRunning = false
    }
}