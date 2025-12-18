package com.dazzle.questgame.player

class Player (var name: String?) {
    var health: Int = 100
    val maxHealth: Int = 100
    var stamina: Int = 100
    val maxStamina: Int = 100
    var mana: Int = 100
    val maxMana: Int = 100
    var rewardsFound: Int = 0
    var room: Int = 0
    val maxRoom: Int = 10

    fun takeDamage(damage: Int) {
        health -= damage
        restoreMana(damage / 2)
        if (health < 0) health = 0
    }

    fun restoreHealth(amount: Int) {
        if (health + amount >= maxHealth) {
            health = maxHealth
        } else health += amount
    }

    fun useStamina(amount: Int): Boolean {
        if (stamina >= amount) {
            stamina -= amount
            return true
        } else return false
    }

    fun restoreStamina(amount: Int) {
        if (stamina + amount >= maxStamina) {
            stamina = maxStamina
        } else stamina += amount
    }

    fun useMana(amount: Int): Boolean {
        if (mana >= amount) {
            mana -= amount
            return true
        } else return false
    }

    fun restoreMana(amount: Int) {
        if (mana + amount >= maxMana) {
            mana = maxMana
        } else mana += amount
    }

    fun isAlive(): Boolean {
        return health > 0
    }

    fun reset() {
        health = maxHealth
        stamina = maxStamina
        mana = maxMana
        rewardsFound = 0
        room = 0
    }

    fun copy(): Player {
        val newPlayer = Player(name)
        newPlayer.health = this.health
        newPlayer.stamina = this.stamina
        newPlayer.mana = this.mana
        newPlayer.rewardsFound = this.rewardsFound
        newPlayer.room = this.room
        return newPlayer
    }
}