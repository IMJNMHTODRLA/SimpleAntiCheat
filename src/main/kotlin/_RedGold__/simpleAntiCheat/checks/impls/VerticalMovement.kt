package _RedGold__.simpleAntiCheat.checks.impls

import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import org.bukkit.plugin.java.JavaPlugin
import kotlin.math.abs

class VerticalMovement(plugin: JavaPlugin, player: ACPlayer) : Check(plugin, player), PlayerPositionListener {
    override val checkName = "VerticalMovement"
    override val setbackViolation = 5L
    override val resetVLTime = 60L

    override fun onPositionReceive(event: WrapperPlayClientPlayerPosition) {
        val location = event.location
        val oldLocation = player.lastLocation?: return

        val dy: Double = location.y - oldLocation.y

        if (dy == 0.0) return

        if (dy > 0.0)
            if (dy > 2.0) flagAndSetback()
        else
            if (abs(dy) > 8.0) flagAndSetback()
    }
}