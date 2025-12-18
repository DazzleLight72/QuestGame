package com.dazzle.questgame

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import com.dazzle.questgame.ui.theme.QuestGameTheme

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPref = getSharedPreferences("game_prefs", MODE_PRIVATE)
        val savedName = sharedPref.getString("nickname", "")

        if (savedName?.isNotEmpty() == true) {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("NAME", savedName)
            this.startActivity(intent)
            return
        }

        setContent {
            QuestGameTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen()
                }
            }
        }
    }

    @SuppressLint("UnsafeIntentLaunch")
    @Composable
    fun LoginScreen() {
        val context: Context = LocalContext.current

        var playerName by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Квест Игра",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            OutlinedTextField(
                value = playerName,
                onValueChange = { playerName = it },
                label = { Text("Введите ваш ник") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )

            Button(
                onClick = {
                    if (playerName.isNotBlank()) {
                        val sharedPref = getSharedPreferences("game_prefs", MODE_PRIVATE)
                        sharedPref.edit {
                            putString("nickname", playerName.trim())
                        }

                        intent = Intent(context, MainActivity::class.java)
                        intent.putExtra("NAME", playerName)
                        context.startActivity(intent)
                    }
                },
                enabled = playerName.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Начать игру")
            }
        }
    }
}