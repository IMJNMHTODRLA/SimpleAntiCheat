package _RedGold__.simpleAntiCheat.checks

import _RedGold__.simpleAntiCheat.players.ACPlayer

abstract class Check(
    private val player: ACPlayer
) {
    abstract val checkName: String
    abstract val setbackViolation: Long

    var violation: Long = 0
        private set
    var isEnable: Boolean = true

    private fun flag() = isEnable && ++violation > setbackViolation
    private fun setback() {
        if (!isEnable) return
        if (violation < setbackViolation) return

        player.playerSetback(this)
        violation = 0
    }

    private fun flagAndSetback() {
        if (flag()) setback()
    }
}