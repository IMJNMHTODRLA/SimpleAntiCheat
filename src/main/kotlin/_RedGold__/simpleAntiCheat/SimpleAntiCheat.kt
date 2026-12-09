package _RedGold__.simpleAntiCheat

import _RedGold__.simpleAntiCheat.players.ACPlayerConnectionListener
import _RedGold__.simpleAntiCheat.players.ACPlayerUpdater
import com.github.retrooper.packetevents.PacketEvents
import org.bukkit.plugin.java.JavaPlugin

class SimpleAntiCheat : JavaPlugin() {

    override fun onEnable() {
        ACPlayerUpdater(this)

        PacketEvents.getAPI().eventManager
            .registerListener(ACPlayerConnectionListener())
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
