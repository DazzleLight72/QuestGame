package com.dazzle.questgame.player

class AttackType (
    val attackName: String,
    val attackDamage: Int,
    val costType: CostType,
    val attackCost: Int
) {
    companion object {
        val low = AttackType("Слабый удар", 5, CostType.SP, 10)
        val high = AttackType("Сильный удар", 15,CostType.SP, 40)
        val fireball = AttackType("Огненный шар", 25,CostType.MP, 50)
        val plasmaball = AttackType("Плазменный шар", 40, CostType.MP,100)
    }
}

enum class CostType {
    SP, MP
}