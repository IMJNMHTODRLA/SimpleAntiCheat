package _RedGold__.simpleAntiCheat.checks

import _RedGold__.simpleAntiCheat.checks.impls.*
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.checks.types.VehiclePositionListener
import _RedGold__.simpleAntiCheat.events.behaviors.PlayerPositionEvent
import _RedGold__.simpleAntiCheat.events.behaviors.VehiclePositionEvent
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.protocol.player.User
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove
import org.bukkit.plugin.java.JavaPlugin

class CheckManager(plugin: JavaPlugin, private val player: ACPlayer) : PlayerPositionEvent, VehiclePositionEvent {
    private val checks = mutableSetOf<Check>()

    private val playerPositionListener = mutableSetOf<PlayerPositionListener>()
    private val vehiclePositionListener = mutableSetOf<VehiclePositionListener>()

    init {
        val hMovement = HorizontalMovement(plugin, player)
        val vMovement = VerticalMovement(plugin, player)

        checks.add(hMovement)
        checks.add(vMovement)

        playerPositionListener.add(hMovement)
        playerPositionListener.add(vMovement)

        vehiclePositionListener.add(hMovement)
        vehiclePositionListener.add(vMovement)
    }

    fun setAllEnableType(boolean: Boolean) {
        for (check in checks)
            check.isEnable = boolean
    }

    override fun onPositionReceive(user: User, wrapper: WrapperPlayClientPlayerPosition) {
        if (user.uuid != player.user.uuid)
            return

        for (listener in playerPositionListener)
            listener.onPositionReceive(wrapper)
    }

    override fun onVehiclePositionReceive(user: User, wrapper: WrapperPlayClientVehicleMove) {
        if (user.uuid != player.user.uuid)
            return

        for (listener in vehiclePositionListener)
            listener.onVehiclePositionReceive(wrapper)
    }
}