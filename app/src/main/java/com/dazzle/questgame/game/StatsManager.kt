package com.dazzle.questgame.game

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class StatsManager(
    context: Context
) {
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences("game_stats", Context.MODE_PRIVATE)

    var totalGames: Int = 0
        private set
    var completedGames: Int = 0
        private set

    init {
        loadStats()
    }

    fun loadStats() {
        totalGames = sharedPreferences.getInt("total_games", 0)
        completedGames = sharedPreferences.getInt("completed_games", 0)
    }

    fun saveStats() {
        sharedPreferences.edit {
            putInt("total_games", totalGames)
            putInt("completed_games", completedGames)
        }
    }

    fun gameStarted() {
        totalGames++
        saveStats()
    }

    fun gameCompleted() {
        completedGames++
        saveStats()
    }
}