package com.dazzle.questgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dazzle.questgame.elements.Attack
import com.dazzle.questgame.elements.ChoosePath
import com.dazzle.questgame.game.GameManager
import com.dazzle.questgame.game.StatsManager
import com.dazzle.questgame.elements.MonsterStatus
import com.dazzle.questgame.elements.PlayerStatus
import com.dazzle.questgame.ui.theme.QuestGameTheme
import com.dazzle.questgame.elements.RoomResult
import com.dazzle.questgame.elements.StatisticsCard
import com.dazzle.questgame.elements.state.GameOverState
import com.dazzle.questgame.elements.state.VictoryState

class MainActivity : ComponentActivity() {
    private lateinit var gameManager: GameManager
    private lateinit var statsManager: StatsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        gameManager = GameManager(this, intent.getStringExtra("NAME"))
        statsManager = StatsManager(this)

        setContent {
            QuestGameTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        gameManager = gameManager,
                        statsManager = statsManager
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    gameManager: GameManager,
    statsManager: StatsManager
) {
    val playerState = remember { mutableStateOf(gameManager.player) }
    val gameState = remember { mutableStateOf(gameManager.gameState) }
    val roomResult = remember { mutableStateOf(gameManager.roomResult) }
    val gameResult = remember { mutableStateOf(gameManager.gameResult) }

    fun updateAllStates() {
        playerState.value = gameManager.player.copy()
        gameState.value = gameManager.gameState
        roomResult.value = gameManager.roomResult
        gameResult.value = gameManager.gameResult
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (gameState.value) {
            GameManager.GameState.MENU -> {
                Text(
                    text = "Квест Игра",
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                StatisticsCard(playerState, statsManager)

                Button(
                    onClick = {
                        gameManager.startGame()
                        statsManager.gameStarted()
                        playerState.value = gameManager.player
                        gameState.value = gameManager.gameState
                        roomResult.value = gameManager.roomResult
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Начать игру")
                }
            }

            GameManager.GameState.PLAYING -> {
                Text(
                    text = "Комната ${gameManager.player.room}",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                PlayerStatus(playerState.value)

                Spacer(modifier = Modifier.height(16.dp))

                RoomResult(roomResult.value)

                ChoosePath {
                    gameManager.enterNextRoom()
                    updateAllStates()
                    gameManager.checkVictory()
                    if (gameManager.gameState == GameManager.GameState.VICTORY) {
                        statsManager.gameCompleted()
                        updateAllStates()
                    }
                }
            }

            GameManager.GameState.BATTLE -> {
                Text(
                    text = "БИТВА!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                PlayerStatus(playerState.value)

                Spacer(modifier = Modifier.height(16.dp))

                RoomResult(roomResult.value)

                gameManager.currentMonster?.let { monster ->
                    MonsterStatus(
                        monster = monster,
                        monsterHealth = monster.monsterHealth
                    )
                }

                Attack(gameManager) {
                    updateAllStates()
                    if (!gameManager.player.isAlive()) {
                        gameState.value = GameManager.GameState.GAME_OVER
                        gameResult.value = gameManager.gameResult
                    }
                }
            }

            GameManager.GameState.GAME_OVER -> {
                GameOverState(gameManager, gameState, gameResult)
            }

            GameManager.GameState.VICTORY -> {
                VictoryState(gameManager, gameState, gameResult)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    QuestGameTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            MainScreen(
                modifier = Modifier.padding(innerPadding),
                gameManager = GameManager(LocalContext.current, "test"),
                statsManager = StatsManager(LocalContext.current)
            )
        }
    }
}