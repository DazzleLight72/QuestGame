package com.dazzle.questgame.monster

class Monster(
    val monsterType: MonsterType,
    var monsterHealth: Int,
    val monsterDamage: Int
) {
    fun takeDamage(damage: Int) {
        monsterHealth -= damage
        if (monsterHealth < 0) monsterHealth = 0
    }

    fun isAlive(): Boolean {
        return monsterHealth > 0
    }

    companion object {
        fun createRandomMonster(roomNumber: Int): Monster =
            Monster(
                monsterType = MonsterType.randomMonster(),
                monsterHealth = 10 + roomNumber * 5,
                monsterDamage = 6 + roomNumber * 2
            )

    }
}