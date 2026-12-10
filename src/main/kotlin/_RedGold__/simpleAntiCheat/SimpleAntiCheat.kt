package _RedGold__.simpleAntiCheat

import org.bukkit.plugin.java.JavaPlugin

class SimpleAntiCheat : JavaPlugin() {
    override fun onEnable() {
        SimpleAC.init(this)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
