package _RedGold__.simpleAntiCheat.checks.impls

import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import org.bukkit.plugin.java.JavaPlugin
import kotlin.math.sqrt

class HorizontalMovement(plugin: JavaPlugin, player: ACPlayer) : Check(plugin, player), PlayerPositionListener {
    override val checkName = "HorizontalMovement"
    override val setbackViolation = 5L
    override val resetVLTime = 40L

    override fun onPositionReceive(event: WrapperPlayClientPlayerPosition) {
        val location = event.location
        val oldLocation = player.lastLocation?: return

        val dx: Double = location.x - oldLocation.x
        val dz: Double = location.z - oldLocation.z

        if (dx == 0.0 && dz == 0.0) return

        val distance = sqrt(dx * dx + dz * dz)
        if (distance > 1.8) flagAndSetback()
    }
}