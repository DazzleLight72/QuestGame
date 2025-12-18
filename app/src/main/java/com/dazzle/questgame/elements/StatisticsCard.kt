package com.dazzle.questgame.elements

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.game.StatsManager
import com.dazzle.questgame.player.Player

@Composable
fun StatisticsCard(
    playerState: MutableState<Player>,
    statsManager: StatsManager
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Text(
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .align(Alignment.CenterHorizontally),
                text = playerState.value.name.toString(),
                fontSize = TextUnit(24f, TextUnitType.Sp),
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Статистика",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text("Всего игр: ${statsManager.totalGames}")

            Text("Пройдено успешно: ${statsManager.completedGames}")
        }
    }
}