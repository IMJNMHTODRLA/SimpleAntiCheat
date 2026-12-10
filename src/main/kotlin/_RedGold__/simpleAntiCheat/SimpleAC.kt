package _RedGold__.simpleAntiCheat

import _RedGold__.simpleAntiCheat.events.ACEventManager
import _RedGold__.simpleAntiCheat.players.ACPlayerManager
import com.github.retrooper.packetevents.PacketEvents
import org.bukkit.plugin.java.JavaPlugin

class SimpleAC(plugin: JavaPlugin) {
    companion object {
        private var isInit: Boolean = false
        lateinit var instance: SimpleAC
            private set

        fun init(plugin: JavaPlugin) {
            if (isInit) return
            isInit = true

            instance = SimpleAC(plugin)
        }
    }

    init {
        PacketEvents.getAPI().eventManager
            .registerListener(instance.eventManager)
    }

    val eventManager: ACEventManager = ACEventManager()
    val playerManager: ACPlayerManager = ACPlayerManager(plugin)
}