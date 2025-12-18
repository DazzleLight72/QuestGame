package com.dazzle.questgame.game

import android.content.Context
import android.widget.Toast
import com.dazzle.questgame.monster.Monster
import com.dazzle.questgame.player.AttackType
import com.dazzle.questgame.player.CostType
import com.dazzle.questgame.player.Player

class GameManager (
    val context: Context,
    playerName: String?
) {
    var player = Player(playerName)
    var currentMonster: Monster? = null
    var gameState: GameState = GameState.MENU
    var roomResult: String = ""
    var gameResult: String = ""

    val restoredHealth: Int = 30
    val restoredStamina: Int = 10

    enum class GameState {
        MENU, PLAYING, BATTLE, GAME_OVER, VICTORY
    }

    fun startGame() {
        player.reset()
        gameState = GameState.PLAYING
        enterNextRoom()
    }

    fun enterNextRoom() {
        player.room++
        player.restoreStamina(20)

        if (Math.random() < 0.5) {
            currentMonster = Monster.createRandomMonster(player.room)
            gameState = GameState.BATTLE
            roomResult = "Вы встретили ${currentMonster!!.monsterType.name}!"
        } else {
            player.rewardsFound++
            player.restoreHealth(restoredHealth)
            player.restoreStamina(restoredStamina)
            roomResult = "Вы нашли награду!\n" +
                    "+$restoredHealth HP\n" +
                    "+$restoredStamina SP"
            gameState = GameState.PLAYING
        }
    }

    fun attack(attackType: AttackType) {
        val monster = currentMonster ?: return

        val attackName = attackType.attackName
        val attackDamage = attackType.attackDamage
        val costType = attackType.costType
        val attackCost = attackType.attackCost

        fun damage() {
            monster.takeDamage(attackDamage)
            roomResult = "$attackName нанес $attackDamage урона!"

            if (!monster.isAlive()) {
                roomResult += "\nВы победили ${monster.monsterType.name}!"
                gameState = GameState.PLAYING
                currentMonster = null
            } else {
                player.takeDamage(monster.monsterDamage)
                roomResult += "\n${monster.monsterType.name} атакует и наносит ${monster.monsterDamage} урона!"

                if (!player.isAlive()) {
                    gameState = GameState.GAME_OVER
                    gameResult = "Вы проиграли...\n" +
                            "Причина: Смерть.\n" +
                            "Пройдено комнат: ${player.room - 1}"
                } else if (player.stamina < AttackType.low.attackCost && player.mana < AttackType.fireball.attackCost) {
                    gameState = GameState.GAME_OVER
                    gameResult = "Вы проиграли...\n" +
                            "Причина: Недостаточно выносливости и маны для атаки.\n" +
                            "Пройдено комнат: ${player.room - 1}"
                }
            }
        }

        when (costType) {
            CostType.SP -> {
                if (player.useStamina(attackCost)) {
                    damage()
                } else {
                    Toast.makeText(context, "Недостаточно выносливости!", Toast.LENGTH_SHORT).show()
                }
            }

            CostType.MP -> {
                if (player.useMana(attackCost)) {
                    damage()
                } else {
                    Toast.makeText(context, "Недостаточно маны!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun checkVictory() {
        if (player.room >= player.maxRoom + 1) {
            gameState = GameState.VICTORY
            gameResult = "Поздравляем! Вы прошли все комнаты!\n" +
                    "Найдено наград: ${player.rewardsFound}"
        }
    }
}
