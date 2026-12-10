package _RedGold__.simpleAntiCheat.checks

import _RedGold__.simpleAntiCheat.checks.impls.HorizontalMovement
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.events.behaviors.PlayerPositionEvent
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition

class CheckManager(player: ACPlayer) : PlayerPositionEvent {
    private val playerPositionListener = mutableSetOf<PlayerPositionListener>()

    init {
        playerPositionListener.add(HorizontalMovement(player))
    }

    override fun onPositionReceive(wrapper: WrapperPlayClientPlayerPosition) {
        for (listener in playerPositionListener) {
            listener.onPositionReceive(wrapper)
        }
    }
}