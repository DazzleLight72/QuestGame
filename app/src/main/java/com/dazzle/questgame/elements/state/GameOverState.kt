package com.dazzle.questgame.elements.state

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.game.GameManager

@Composable
fun GameOverState(
    gameManager: GameManager,
    gameState: MutableState<GameManager.GameState>,
    gameResult: MutableState<String>
) {
    Text(
        text = "ИГРА ОКОНЧЕНА",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.padding(bottom = 16.dp)
    )

    Text(
        text = gameResult.value,
        modifier = Modifier.padding(bottom = 24.dp),
        textAlign = TextAlign.Center
    )

    Button(onClick = {
        gameManager.gameState = GameManager.GameState.MENU
        gameState.value = gameManager.gameState
    }) {
        Text("В главное меню")
    }
}