package _RedGold__.simpleAntiCheat.checks.impls

import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.impls.HorizontalMovement.FuckingXZLocation
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.checks.types.VehiclePositionListener
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.protocol.world.Location
import com.github.retrooper.packetevents.util.Vector3d
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove
import org.bukkit.plugin.java.JavaPlugin
import kotlin.math.abs
import kotlin.math.sqrt

class VerticalMovement(plugin: JavaPlugin, player: ACPlayer) :
    Check(plugin, player),
    PlayerPositionListener, VehiclePositionListener {
    override val checkName = "VerticalMovement"
    override val setbackViolation = 5L
    override val resetVLTime = 60L

    private fun positionCheck(y: Double) {
        val oldLocation = player.lastLocation?: return

        val dy: Double = y - oldLocation.y
        if (dy == 0.0) return

        if (dy > 0.0)
            if (dy > 5.0) flagAndSetback()
        else
            if (abs(dy) > 10.0) flagAndSetback()
    }


    override fun onPositionReceive(event: WrapperPlayClientPlayerPosition) {
        positionCheck(event.location.y)
    }

    override fun onVehiclePositionReceive(event: WrapperPlayClientVehicleMove) {
        positionCheck(event.position.y)
    }
}