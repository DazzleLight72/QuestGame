package com.dazzle.questgame.elements

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.player.AttackType
import com.dazzle.questgame.game.GameManager

@Composable
fun AttackButton(
    attackType: AttackType,
    gameManager: GameManager,
    onAttack: () -> Unit
) {
    Button(
        onClick = {
            gameManager.attack(attackType)
            onAttack()
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            textAlign = TextAlign.Center,
            text = "${attackType.attackName}\n" +
                "(${attackType.attackDamage} DMG, ${attackType.attackCost} ${attackType.costType})")
    }
}