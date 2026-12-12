package _RedGold__.simpleAntiCheat.players

import com.github.retrooper.packetevents.protocol.player.User
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID

class ACPlayerManager(private val plugin: JavaPlugin) {
    private class ACPlayerUpdater(plugin: JavaPlugin, players: ACPlayerManager) {
        init {
            Bukkit.getScheduler().runTaskTimer(plugin, Runnable {
                players.players.values.forEach {
                    it.update()
                }
            }, 0L, 1L)
        }
    }

    private val updater: ACPlayerUpdater = ACPlayerUpdater(plugin, this)
    private val players: MutableMap<UUID, ACPlayer> = mutableMapOf()

    fun add(user: User) = players.put(user.uuid, ACPlayer(plugin, user))
    fun remove(uuid: UUID) = players.remove(uuid)

    fun get(uuid: UUID) = players[uuid]
}