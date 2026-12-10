package _RedGold__.simpleAntiCheat.checks

import _RedGold__.simpleAntiCheat.players.ACPlayer

abstract class Check(protected val player: ACPlayer) {
    abstract val checkName: String
    abstract val setbackViolation: Long

    var violation: Long = 0
        private set
    var isEnable: Boolean = true

    protected fun flag() = isEnable && ++violation > setbackViolation
    protected fun setback() {
        if (!isEnable) return
        if (violation < setbackViolation) return

        player.playerSetback(this)
        violation = 0
    }

    protected fun flagAndSetback() {
        if (flag()) setback()
    }
}