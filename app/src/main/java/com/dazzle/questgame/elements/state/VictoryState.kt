package com.dazzle.questgame.elements.state

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.R
import com.dazzle.questgame.game.GameManager

@Composable
fun VictoryState(
    gameManager: GameManager,
    gameState: MutableState<GameManager.GameState>,
    gameResult: MutableState<String>
) {
    Text(
        text = "ПОБЕДА!",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(bottom = 16.dp)
    )

    Text(
        text = gameResult.value,
        modifier = Modifier.padding(bottom = 24.dp),
        textAlign = TextAlign.Center
    )

    Text(
        text = "В качестве награды посмотрите на этого кошк",
        modifier = Modifier.padding(bottom = 24.dp),
        textAlign = TextAlign.Center
    )

    Image(
        modifier = Modifier
            .padding(bottom = 24.dp)
            .size(400.dp),
        painter = painterResource(id = R.drawable.win1),
        contentDescription = "cat"
    )

    Button(onClick = {
        gameManager.gameState = GameManager.GameState.MENU
        gameState.value = gameManager.gameState
    }) {
        Text("В главное меню")
    }
}