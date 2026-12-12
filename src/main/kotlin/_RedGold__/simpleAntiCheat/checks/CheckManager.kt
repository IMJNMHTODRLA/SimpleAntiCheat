package _RedGold__.simpleAntiCheat.checks

import _RedGold__.simpleAntiCheat.checks.impls.*
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.events.behaviors.PlayerPositionEvent
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import org.bukkit.plugin.java.JavaPlugin

class CheckManager(plugin: JavaPlugin, player: ACPlayer) : PlayerPositionEvent {
    private val checks = mutableSetOf<Check>()
    private val playerPositionListener = mutableSetOf<PlayerPositionListener>()

    init {
        val hMovement = HorizontalMovement(plugin, player)
        val vMovement = VerticalMovement(plugin, player)

        checks.add(hMovement)
        checks.add(vMovement)

        playerPositionListener.add(hMovement)
        playerPositionListener.add(vMovement)
    }

    override fun onPositionReceive(wrapper: WrapperPlayClientPlayerPosition) {
        for (listener in playerPositionListener)
            listener.onPositionReceive(wrapper)
    }

    fun setAllEnableType(boolean: Boolean) {
        for (check in checks)
            check.isEnable = boolean
    }
}