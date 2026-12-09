package _RedGold__.simpleAntiCheat.players

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class ACPlayerUpdater {
    constructor(plugin: JavaPlugin) {
        Bukkit.getScheduler().runTaskTimer(plugin, Runnable {
            ACPlayerManager.update()
        }, 0L, 1L)
    }
}