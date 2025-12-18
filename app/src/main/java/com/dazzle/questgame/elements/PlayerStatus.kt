package com.dazzle.questgame.elements

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.player.Player

@Composable
fun PlayerStatus(player: Player) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = player.name.toString(),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text("HP: ${player.health}/${player.maxHealth}")
            Text("SP: ${player.stamina}/${player.maxStamina}")
            Text("MP: ${player.mana}/${player.maxMana}")
            Text("Найдено наград: ${player.rewardsFound}")
            Text("Комната: ${player.room}/${player.maxRoom}")
        }
    }
}