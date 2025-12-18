package com.dazzle.questgame.monster

import com.dazzle.questgame.R

class MonsterType (
    val name: String,
    val image: Int
) {
    companion object {
        fun randomMonster(): MonsterType {
            val monsters = listOf(werewolf, bargest, krokotun, runicGolem)
            return monsters.random()
        }

        val werewolf = MonsterType("Волколак", R.drawable.werewolf)
        val bargest = MonsterType("Баргест", R.drawable.bargest)
        val krokotun = MonsterType("Крокотун", R.drawable.krokotun)
        val runicGolem = MonsterType("Рунический голем", R.drawable.runic_golem)
    }
}