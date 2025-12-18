package com.dazzle.questgame.elements

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.monster.Monster

@Composable
fun MonsterStatus(
    monster: Monster,
    monsterHealth: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(100.dp)
        ) {
            Column(
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Text(
                    text = monster.monsterType.name,
                    style = MaterialTheme.typography.headlineSmall
                )

                Text("HP: $monsterHealth")

                Text("DMG: ${monster.monsterDamage}")
            }

            Image(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(100.dp),
                contentScale = ContentScale.Fit,
                painter = painterResource(monster.monsterType.image),
                contentDescription = "monster"
            )
        }
    }
}