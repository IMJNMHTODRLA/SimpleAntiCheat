package _RedGold__.simpleAntiCheat.checks.impls

import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.types.PlayerPositionListener
import _RedGold__.simpleAntiCheat.players.ACPlayer
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import kotlin.math.sqrt

class HorizontalMovement(player: ACPlayer) : Check(player), PlayerPositionListener {
    override val checkName = "HorizontalMovement"
    override val setbackViolation = 5L

    override fun onPositionReceive(event: WrapperPlayClientPlayerPosition) {
        val location = event.location
        val oldLocation = player.lastLocation?: return

        val dx: Double = location.x - oldLocation.x
        val dy: Double = location.x - oldLocation.y
        val dz: Double = location.x - oldLocation.z

        if (dx <= 0.0 || dy <= 0.0 || dz <= 0.0) return

        val distance = sqrt(dx * dx + dy * dy + dz * dz)

        if (distance > 10.0) flagAndSetback()
    }
}