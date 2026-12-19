package _RedGold__.simpleAntiCheat.checks.impls

import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.checks.types.VehiclePositionListener
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove
import com.github.retrooper.packetevents.protocol.world.Location
import com.github.retrooper.packetevents.util.Vector3d
import org.bukkit.plugin.java.JavaPlugin
import kotlin.math.sqrt

class HorizontalMovement(plugin: JavaPlugin, player: ACPlayer) :
    Check(plugin, player),
    PlayerPositionListener, VehiclePositionListener {
    override val checkName = "HorizontalMovement"
    override val setbackViolation = 5L
    override val resetVLTime = 40L

    private class FuckingXZLocation(val x: Double, val z: Double) {
        constructor(location: Location) : this(location.x, location.z)
        constructor(location: Vector3d) : this(location.x, location.z)
    }

    private fun positionCheck(location: FuckingXZLocation) {
        val oldLocation = player.lastLocation?: return

        val dx: Double = location.x - oldLocation.x
        val dz: Double = location.z - oldLocation.z

        if (dx == 0.0 && dz == 0.0) return

        val distance = sqrt(dx * dx + dz * dz)
        if (distance > 4.0) flagAndSetback()
    }

    override fun onPositionReceive(event: WrapperPlayClientPlayerPosition) {
        positionCheck(FuckingXZLocation(event.location))
    }

    override fun onVehiclePositionReceive(event: WrapperPlayClientVehicleMove) {
        positionCheck(FuckingXZLocation(event.position))
    }
}