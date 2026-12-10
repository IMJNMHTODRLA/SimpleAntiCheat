package _RedGold__.simpleAntiCheat.players

import _RedGold__.simpleAntiCheat.SimpleAC
import _RedGold__.simpleAntiCheat.checks.Check
import _RedGold__.simpleAntiCheat.checks.CheckManager
import com.github.retrooper.packetevents.protocol.player.User
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.Player

class ACPlayer(val user: User) {
    private val miniMsg = MiniMessage.miniMessage()

    init {
        SimpleAC.instance.eventManager.addEvents(this)
    }

    val checkManager = CheckManager(this)
    val player: Player? get() = Bukkit.getPlayer(user.uuid)
    val location: Location? = player?.location?.clone()

    var lastLocation: Location? = null
        private set

    fun update() {
        lastLocation = location?.clone()
    }

    fun playerSetback(check: Check) {
        val player = player?: return

        if (!player.isOnline) return

        val message = miniMsg.deserialize("""
            <dark_gray><italic>너...🔥🔥 지금🕧🕧 <red><bold><italic>⚠️⚠️안.티.치.트⚠️⚠️<dark_gray><italic>에 <white><italic><bold>*Checked*<dark_gray><italic>됐어☣️☣️⚠️⚠️⚠️💀💀😎😎 
            <dark_gray><italic>핵☣️ 사용 가능✅ 서버라 하더라도, <white><bold><italic>서버에 영향이 안 가는 정도로만 하자! 
            <dark_gray>[check_name: ${check.checkName}, violation: ${check.violation}]
        """.trimIndent().replace("\n", " "))

        user.sendMessage(message)
        player.teleport(lastLocation?: player.location)
    }
}