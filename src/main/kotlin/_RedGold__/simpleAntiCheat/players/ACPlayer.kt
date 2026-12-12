package _RedGold__.simpleAntiCheat.players

import _RedGold__.simpleAntiCheat.SimpleAC
import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.CheckManager
import com.github.retrooper.packetevents.protocol.player.User
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin

class ACPlayer(plugin: JavaPlugin, val user: User) {
    private val miniMsg = MiniMessage.miniMessage()

    val checkManager = CheckManager(plugin, this)
    val settings = ACPlayerSettings()

    val player: Player? get() = Bukkit.getPlayer(user.uuid)
    val location: Location? get() = player?.location?.clone()

    init {
        SimpleAC.instance.eventManager.addEvents(checkManager)
    }

    private var nextTeleport: Location? = null

    private var lastLocationTime: Long = 0
    var lastLocation: Location? = null
        private set

    fun update() {
        nextTeleport?.let {
            player?.teleport(it)
            nextTeleport = null
        }

        val passedTime = System.currentTimeMillis() - lastLocationTime

        if (passedTime > 50) {
            lastLocation = location?.clone()
            lastLocationTime = System.currentTimeMillis()
        }
    }

    fun playerFlag(check: Check) {
        if (settings.sendFlagMessage) {
            val message = miniMsg.deserialize("<dark_gray>[check_name: ${check.checkName}, VL: ${check.violation}]")
            user.sendMessage(message)
        }

        lastLocationTime = System.currentTimeMillis() + 50
    }

    fun playerSetback() {
        val player = player?: return

        if (!player.isOnline) return

        if (settings.sendSetbackMessage) {
            val message = miniMsg.deserialize("""
                <dark_gray><italic>너...🔥🔥 지금 <reset><red><bold>안.티.치.트<reset><dark_gray><italic>에 <reset><white><bold>*Checked*<reset><dark_gray><italic>됐어
                <reset><green>핵 가능✅ <dark_gray><italic>서버라 하더라도, <reset><white><bold>서버에 영향이 안 가는 정도로만 하자!
            """.trimIndent())

            user.sendMessage(message)
        }

        nextTeleport = lastLocation?: player.location
        lastLocationTime = System.currentTimeMillis() + 50
    }
}