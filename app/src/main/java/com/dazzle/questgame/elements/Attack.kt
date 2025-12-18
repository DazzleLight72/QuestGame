package com.dazzle.questgame.elements

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.player.AttackType
import com.dazzle.questgame.game.GameManager

@Composable
fun Attack(
    gameManager: GameManager,
    onAttack: () -> Unit
) {
    Text(
        text = "Выберите атаку",
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(bottom = 8.dp)
    )

    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .weight(0.5f)
                .padding(end = 8.dp)
        ) {
            AttackButton(AttackType.low, gameManager) {
                onAttack()
            }

            AttackButton(AttackType.high, gameManager) {
                onAttack()
            }
        }

        Column(
            modifier = Modifier.weight(0.5f)
        ) {
            AttackButton(AttackType.fireball, gameManager) {
                onAttack()
            }

            AttackButton(AttackType.plasmaball, gameManager) {
                onAttack()
            }
        }
    }
}